from pathlib import Path
from PIL import Image,ImageOps,ImageDraw
ROOT=Path(__file__).resolve().parents[1]
ART=ROOT/'artifacts'
for name in ['welcome','circuit','hint','connected','rush']:
    im=Image.open(ART/(name+'-full.png')).convert('RGB')
    # Crop actual browser content. No game state or UI text is altered.
    if name=='welcome':box=(0,0,im.width,min(im.height,1065))
    elif name=='connected':box=(290,268,975,min(im.height,1280))
    else:box=(35,268,min(im.width,1230),min(im.height,1070))
    im.crop(box).save(ART/(name+'.png'))
guide=Image.open(ART/'guide-full.png').convert('RGB')
guide.crop((0,0,guide.width,min(guide.height,1050))).save(ART/'guide.png')
thumb=Image.new('RGB',(1200,800),'#0b1528')
game=Image.open(ART/'connected-full.png').convert('RGB')
game=game.crop((310,280,955,960))
game=ImageOps.contain(game,(590,620));thumb.paste(game,(580,100))
from PIL import ImageFont
d=ImageDraw.Draw(thumb)
d.text((55,110),'PULSEPATH',font=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',54),fill='#67f5c6')
d.text((55,190),'CIRCUIT RUSH',font=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',32),fill='#f1f5ff')
for y,line in [(295,'Rotate. Connect.'),(345,'Find your rhythm.'),(450,'Untimed practice'),(490,'60-second booth rounds'),(530,'Keyboard + hints')]:
    d.text((55,y),line,font=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',25),fill='#acbbd2')
d.text((55,720),'Original game by Hariprasanth T',font=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',20),fill='#acbbd2')
thumb.save(ART/'thumbnail.jpg',quality=93)
thumb.resize((600,400)).save(ART/'thumbnail-preview.jpg')
print('Prepared genuine capture crops and project thumbnail.')
