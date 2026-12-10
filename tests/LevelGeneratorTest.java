import java.util.*;

public class LevelGeneratorTest {
    public static void main(String[] args) {
        Set<String> paths = new HashSet<>();
        for (int seed = 1; seed <= 40; seed++) {
            var level = LevelGenerator.create(seed);
            if (level.tiles().length != 16 || level.rotations().length != 16)
                throw new AssertionError("Board dimensions");
            if (!LevelGenerator.solved(level, new int[16]))
                throw new AssertionError("Canonical route not solved: " + seed);
            if (LevelGenerator.solved(level, level.rotations()))
                throw new AssertionError("Initial state already solved: " + seed);
            if (level.path().get(0) != 0 || level.path().get(level.path().size() - 1) != 15)
                throw new AssertionError("Endpoints");
            if (new HashSet<>(level.path()).size() != level.path().size())
                throw new AssertionError("Repeated path cell");
            if (!LevelGenerator.json(level).equals(LevelGenerator.json(LevelGenerator.create(seed))))
                throw new AssertionError("Seed nondeterminism");
            paths.add(level.path().toString());
            for (int mask : level.tiles()) if (Integer.bitCount(mask) != 2) throw new AssertionError("Wire degree");
            for (int i = 0; i < 16; i++)
                if (LevelGenerator.rotate(level.tiles()[i], 4) != level.tiles()[i])
                    throw new AssertionError("Rotation identity");
        }
        if (paths.size() < 15) throw new AssertionError("Insufficient route variety");
        System.out.println("PASS: 40 levels, guaranteed paths, initial scramble, reproducibility, wire degree and rotation identity. Distinct routes: " + paths.size());
    }
}
