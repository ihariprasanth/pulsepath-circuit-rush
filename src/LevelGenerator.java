import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Builds original solvable circuit fixtures. No game-brand or third-party data.
 */
public class LevelGenerator {
    public record Level(int seed, int[] tiles, int[] rotations, List<Integer> path) {
    }

    static final int[] DR = {-1, 0, 1, 0}, DC = {0, 1, 0, -1}, BITS = {1, 2, 4, 8};

    public static int rotate(int mask, int turns) {
        int r = Math.floorMod(turns, 4);
        return ((mask << r) | (mask >> (4 - r))) & 15;
    }

    private static boolean route(int cell, boolean[] seen, List<Integer> path, Random rng) {
        seen[cell] = true;
        path.add(cell);
        if (cell == 15) return true;
        List<Integer> dirs = new ArrayList<>(List.of(0, 1, 2, 3));
        Collections.shuffle(dirs, rng);
        for (int d : dirs) {
            int r = cell / 4 + DR[d], c = cell % 4 + DC[d];
            if (r >= 0 && r < 4 && c >= 0 && c < 4 && !seen[r * 4 + c] && route(r * 4 + c, seen, path, rng))
                return true;
        }
        path.remove(path.size() - 1);
        seen[cell] = false;
        return false;
    }

    private static int direction(int from, int to) {
        int delta = to - from;
        if (delta == -4) return 1;
        if (delta == 1) return 2;
        if (delta == 4) return 4;
        if (delta == -1) return 8;
        throw new IllegalArgumentException("Non-adjacent route cells");
    }

    public static Level create(int seed) {
        Random rng = new Random(seed);
        List<Integer> path = new ArrayList<>();
        if (!route(0, new boolean[16], path, rng)) throw new IllegalStateException("No route");
        int[] tiles = new int[16], rotations = new int[16];
        for (int i = 0; i < 16; i++) {
            tiles[i] = rng.nextBoolean() ? 5 : 3;
            rotations[i] = rng.nextInt(4);
        }
        for (int n = 0; n < path.size(); n++) {
            int cell = path.get(n), in = n == 0 ? 8 : direction(cell, path.get(n - 1)), out = n == path.size() - 1 ? 2 : direction(cell, path.get(n + 1));
            tiles[cell] = in | out;
        }
        Level result = new Level(seed, tiles, rotations, List.copyOf(path));
        if (solved(result, rotations)) rotations[0] = (rotations[0] + 1) % 4;
        return result;
    }

    public static boolean solved(Level level, int[] rotations) {
        boolean[] seen = new boolean[16];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        if ((rotate(level.tiles[0], rotations[0]) & 8) != 0) {
            seen[0] = true;
            q.add(0);
        }
        while (!q.isEmpty()) {
            int cell = q.remove();
            for (int d = 0; d < 4; d++) {
                int r = cell / 4 + DR[d], c = cell % 4 + DC[d];
                if (r < 0 || r >= 4 || c < 0 || c >= 4) continue;
                int next = r * 4 + c;
                if (!seen[next] && (rotate(level.tiles[cell], rotations[cell]) & BITS[d]) != 0 && (rotate(level.tiles[next], rotations[next]) & BITS[(d + 2) % 4]) != 0) {
                    seen[next] = true;
                    q.add(next);
                }
            }
        }
        return seen[15] && (rotate(level.tiles[15], rotations[15]) & 2) != 0;
    }

    private static String array(int[] value) {
        return Arrays.toString(value);
    }

    public static String json(Level level) {
        return "{\"seed\":" + level.seed + ",\"tiles\":" + array(level.tiles) + ",\"rotations\":" + array(level.rotations) + ",\"path\":" + level.path + "}";
    }

    public static void main(String[] args) throws Exception {
        Path out = Path.of(args.length > 0 ? args[0] : "dist/levels.json");
        Files.createDirectories(out.toAbsolutePath().getParent());
        StringJoiner all = new StringJoiner(",\n", "[\n", "\n]\n");
        for (int seed = 1; seed <= 40; seed++) all.add(json(create(seed)));
        Files.writeString(out, all.toString(), StandardCharsets.UTF_8);
        System.out.println("Wrote 40 solvable, initially unsolved circuits to " + out);
    }
}
