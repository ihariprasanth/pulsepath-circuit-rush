from pathlib import Path
from PIL import Image, ImageDraw, ImageFont, ImageOps
import imageio_ffmpeg, json, subprocess, hashlib

ROOT=Path(__file__).resolve().parents[1]
ART=ROOT/'artifacts'
ART.mkdir(exist_ok=True)
font=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',23)
bold=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',36)
small=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',18)
scenes=[
 ('welcome.png','PulsePath - Circuit Rush','An original event mini-game by Hariprasanth T.',15),
 ('circuit.png','Rotate. Connect. Follow the pulse.','Reciprocal wire ends carry power from IN to OUT. No account is required.',19),
 ('hint.png','A useful hint, without solving the board','Hints highlight an unaligned tile on a verified route and cost 100 points.',17),
 ('connected.png','A real completed circuit','Moves and hints affect the score. Personal bests stay in this browser.',18),
 ('rush.png','One game, two paces','Untimed practice or a 60-second booth round. Keyboard support and optional sound.',18),
 ('guide.png','Original Java tooling + browser game','40 deterministic circuits. MIT source and documented JetBrains IDE tooling.',15)
]
for i,(name,title,caption,duration) in enumerate(scenes):
    raw=Image.open(ART/name).convert('RGB')
    frame=Image.new('RGB',(1200,676),'#0b1528')
    draw=ImageDraw.Draw(frame)
    draw.text((40,24),'PULSEPATH / CIRCUIT RUSH',font=small,fill='#67f5c6')
    draw.text((40,58),title,font=bold,fill='#f1f5ff')
    image=ImageOps.contain(raw,(1100,440))
    frame.paste(image,((1200-image.width)//2,125))
    draw.text((40,591),caption,font=font,fill='#d9e6f5')
    draw.text((40,638),'Genuine browser captures | No simulated game results',font=small,fill='#acbbd2')
    frame.save(ART/f'scene-{i}.png')
manifest=ART/'demo-scenes.ffconcat'
manifest.write_text('ffconcat version 1.0\n'+''.join(f"file 'scene-{i}.png'\nduration {scene[3]}\n" for i,scene in enumerate(scenes))+f"file 'scene-{len(scenes)-1}.png'\n",encoding='utf8')
video=ART/'pulsepath-demo.mp4'
result=subprocess.run([imageio_ffmpeg.get_ffmpeg_exe(),'-y','-f','concat','-safe','0','-i',str(manifest),'-vf','fps=24,format=yuv420p','-c:v','libx264','-preset','medium','-crf','21','-movflags','+faststart',str(video)],stdout=subprocess.DEVNULL,stderr=subprocess.PIPE)
if result.returncode:raise RuntimeError(result.stderr.decode(errors='replace')[-5000:])
contact=Image.new('RGB',(1200,338*3),'#0b1528')
for i in range(len(scenes)):
    contact.paste(Image.open(ART/f'scene-{i}.png').resize((600,338)),((i%2)*600,(i//2)*338))
contact.save(ART/'demo-contact.png')
print(json.dumps({'video':str(video),'duration_seconds':imageio_ffmpeg.count_frames_and_secs(str(video))[1],'sha256':hashlib.file_digest(video.open('rb'),'sha256').hexdigest()}))
