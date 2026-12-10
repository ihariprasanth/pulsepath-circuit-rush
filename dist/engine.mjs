export const N=1,E=2,S=4,W=8;
export function rotate(mask, turns=1){const r=((turns%4)+4)%4;return ((mask<<r)|(mask>>(4-r)))&15;}
export function poweredCells(level, rotations){
 const masks=level.tiles.map((m,i)=>rotate(m,rotations[i]||0)), seen=new Set(), queue=[];
 if(masks[0]&W){seen.add(0);queue.push(0);}
 const directions=[[-1,0,N,S],[0,1,E,W],[1,0,S,N],[0,-1,W,E]];
 while(queue.length){const index=queue.shift(),r=Math.floor(index/4),c=index%4;
  for(const[dr,dc,out,into]of directions){const rr=r+dr,cc=c+dc;if(rr<0||rr>3||cc<0||cc>3)continue;const next=rr*4+cc;if(!seen.has(next)&&(masks[index]&out)&&(masks[next]&into)){seen.add(next);queue.push(next);}}
 }
 return {cells:[...seen],solved:seen.has(15)&&Boolean(masks[15]&E),masks};
}
export function connectionNames(mask){return[[N,'north'],[E,'east'],[S,'south'],[W,'west']].filter(([bit])=>mask&bit).map(([,name])=>name).join(' and ');}
export function nextHint(level,rotations){return level.path.find(i=>rotate(level.tiles[i],rotations[i])!==level.tiles[i])??null;}
export function roundScore(moves,hints,remainingSeconds=0){return Math.max(100,1000-moves*15-hints*100)+Math.max(0,Math.floor(remainingSeconds))*5;}
