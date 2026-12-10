import {test} from 'node:test';import assert from 'node:assert/strict';import {readFileSync} from 'node:fs';
import {rotate,poweredCells,nextHint,roundScore,connectionNames} from '../dist/engine.mjs';
const levels=JSON.parse(readFileSync(new URL('../dist/levels.json',import.meta.url),'utf8'));
test('Java-authored canonical routes solve all 40 browser levels; scrambles do not',()=>{assert.equal(levels.length,40);for(const l of levels){assert.equal(poweredCells(l,Array(16).fill(0)).solved,true,'canonical '+l.seed);assert.equal(poweredCells(l,l.rotations).solved,false,'scrambled '+l.seed);}});
test('four rotations preserve all masks and reverse rotation cancels',()=>{for(let m=0;m<16;m++){assert.equal(rotate(m,4),m);assert.equal(rotate(rotate(m),-1),m);}});
test('a source without a west connection never powers the board',()=>{const l={tiles:Array(16).fill(5)};assert.deepEqual(poweredCells(l,Array(16).fill(0)).cells,[]);});
test('hints identify an actually misaligned route tile',()=>{for(const l of levels){const i=nextHint(l,l.rotations);assert.ok(l.path.includes(i));assert.notEqual(rotate(l.tiles[i],l.rotations[i]),l.tiles[i]);assert.equal(nextHint(l,Array(16).fill(0)),null);}});
test('scoring accounts for moves, hints and rush time without going negative',()=>{assert.equal(roundScore(10,1,20),850);assert.equal(roundScore(100,20,0),100);assert.equal(roundScore(0,0,-4),1000);});
test('connections have text alternatives',()=>{assert.equal(connectionNames(3),'north and east');assert.equal(connectionNames(12),'south and west');});
