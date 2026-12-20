
package com.sitraka.fihirana
import android.content.*;import android.graphics.*;import android.graphics.drawable.*;import android.media.*;import android.os.*;import android.view.*;import android.widget.*
import androidx.appcompat.app.AppCompatActivity
data class Q(val raw:String){val p=raw.split("|");val text=p[0];val correct=p[1];val wrong=listOf(p[2],p[3],p[4]);val ref=p[5];val diff=p[6].toInt()}
class MainActivity:AppCompatActivity(){
 val base=listOf(Q("Andro fahafiry no Sabata araka ny Baiboly?|Andro fahafito|Andro voalohany|Andro fahadimy|Andro fahenina|Eksodosy 20:10|1"),
Q("Iza no nanorina ny sambofiara?|Noa|Mosesy|Abrahama|Davida|Genesisy 6:14|1"),
Q("Iza no renin'i Jesosy?|Maria|Marta|Elisabeta|Rota|Matio 1:18|1"),
Q("Firy ny mpianatr'i Jesosy roa ambin'ny folo?|12|10|7|70|Matio 10:1|1"),
Q("Iza no mpanjaka nanorina ny tempoly voalohany?|Solomona|Davida|Saoly|Hezekia|1 Mpanjaka 6:1|1"),
Q("Inona no nataon'Andriamanitra tamin'ny andro fahafito?|Nitsahatra|Namorona ny olona|Namorona ny masoandro|Namorona ny biby|Genesisy 2:2|1"),
Q("Iza no nitarika ny Isiraely nivoaka avy tany Egypta?|Mosesy|Josoa|Arona|Samuela|Eksodosy 3:10|1"),
Q("Aiza no teraka Jesosy?|Betlehema|Nazareta|Jerosalema|Kapernaomy|Matio 2:1|1"),
Q("Iza no namadika an'i Jesosy?|Jodasy Iskariota|Petera|Jaona|Toma|Matio 26:47|1"),
Q("Firy andro no namoronan'Andriamanitra izao tontolo izao?|6 andro|7 andro|5 andro|40 andro|Genesisy 1|1"),
Q("Iza no lehilahy voalohany?|Adama|Noa|Abrahama|Enoka|Genesisy 2:7|1"),
Q("Iza no vehivavy voalohany?|Eva|Sara|Rebeka|Lea|Genesisy 3:20|1"),
Q("Inona no sakafo nomen'Andriamanitra tany an'efitra?|Mana|Mofo sy trondro|Vary|Voankazo|Eksodosy 16:15|1"),
Q("Iza no nandresy an'i Goliata?|Davida|Saoly|Jonatana|Samsona|1 Samoela 17:50|1"),
Q("Firy ny didy folo?|10|7|12|5|Eksodosy 20|1"),
Q("Iza no nanonofy tohatra miakatra any an-danitra?|Jakoba|Josefa|Daniela|Ezekiela|Genesisy 28:12|2"),
Q("Inona no anaran'ny tendrombohitra nanomezana ny didy folo?|Sinay|Karmela|Nebo|Oliva|Eksodosy 19:20|2"),
Q("Iza no mpaminany nitelina trondro lehibe?|Jona|Elia|Isaia|Jeremia|Jona 1:17|2"),
Q("Firy taona no nirenirenen'ny Isiraely tany an'efitra?|40 taona|7 taona|12 taona|70 taona|Nomery 14:33|2"),
Q("Iza no nanoratra ny Apokalypsy?|Jaona|Paoly|Petera|Lioka|Apokalypsy 1:1|2"),
Q("Inona no fahagagana voalohany nataon'i Jesosy?|Nampody rano ho divay|Nanasitrana jamba|Namoky 5000|Nandeha ambony rano|Jaona 2:11|2"),
Q("Iza no renin'i Jaona Mpanao Batisa?|Elisabeta|Maria|Ana|Salome|Lioka 1:13|2"),
Q("Inona no anaran'ny renirano nanaovana batisa an'i Jesosy?|Jordana|Nily|Eofrata|Kidrona|Matio 3:13|2"),
Q("Iza no mpanjaka nanonofy sary volamena?|Nebokadnezara|Beltsazara|Kyrosy|Dariosy|Daniela 2:1|2"),
Q("Firy ny boky ao amin'ny Baiboly protestanta?|66|73|39|27|Baiboly|2"),
Q("Iza no nampiseho ny lalan'i Jesosy tany an'efitra?|Jaona Mpanao Batisa|Elia|Mosesy|Anjely|Matio 3:3|2"),
Q("Inona no nomen'i Jesosy ho fahatsiarovana Azy?|Fanasan'ny Tompo|Batisa ihany|Sabata ihany|Paska ihany|Lioka 22:19|2"),
Q("Iza no vehivavy mpanjaka nitsidika an'i Solomona?|Mpanjakavavin'i Sheba|Estera|Jezebela|Atalia|1 Mpanjaka 10:1|2"),
Q("Inona no loza farany tany Egypta?|Fahafatesan'ny lahimatoa|Valala|Havandra|Maizina|Eksodosy 11:5|2"),
Q("Iza no namonjy ny Jiosy tamin'ny andron'i Estera?|Estera sy Mordekay|Nehemia|Ezra|Daniela|Estera 4:14|2"),
Q("Oviana no manomboka ny Sabata araka ny Baiboly?|Filentehan'ny masoandro Zoma|Misasa alina Zoma|Maraina Sabotsy|Filentehan'ny masoandro Sabotsy|Levitikosy 23:32|3"),
Q("Inona no didy fahefatra?|Mahatsiarova ny andro Sabata|Aza mamono|Aza mangalatra|Manajà ny ray|Eksodosy 20:8|3"),
Q("Araka ny Advantista, inona no toetry ny maty?|Torimaso tsy mahatsiaro tena|Mandeha avy hatrany any an-danitra|Miverina ho biby|Mijaly any amin'ny afo|Mpitoriteny 9:5|3"),
Q("Inona no antsoina hoe fahamarinana ankehitriny amin'ny 2 Petera 1:12?|Present Truth|Fanambarana vaovao|Fahagagana|Faminaniana ihany|2 Petera 1:12|3"),
Q("Iza no naminany ny 2300 hariva sy maraina?|Daniela|Ezekiela|Zakaria|Amosa|Daniela 8:14|3"),
Q("Inona no hitranga amin'ny 2300 andro araka ny Daniela 8:14?|Hodiovina ny fitoerana masina|Ho rava Jerosalema|Ho teraka Jesosy|Hifarana ny Sabata|Daniela 8:14|3"),
Q("Inona no sakafo nomen'Andriamanitra voalohany ho an'ny olona?|Voankazo sy voa ary anana|Hena|Trondro|Ronono sy tantely|Genesisy 1:29|3"),
Q("Araka ny Levitikosy 11, inona no biby madio?|Mizara kitro sady mandinika|Kisoa|Sohavaly|Bitro|Levitikosy 11:3|3"),
Q("Inona no mariky ny bibidia araka ny Advantista?|Fanovana ny Sabata ho Alahady|Karatra amin'ny tanana|Code barre|Vola|Apokalypsy 13|3"),
Q("Firy ny anjely ao amin'ny hafatra telo anjely?|3|4|7|12|Apokalypsy 14:6-12|3"),
Q("Inona no antsoin'ny anjely voalohany?|Matahora an'Andriamanitra ary omeo voninahitra Izy|Babylona efa lavo|Aza mandray ny marika|Mivoaha avy ao Babylona|Apokalypsy 14:7|3"),
Q("Iza no Mpisoronabe any an-danitra ankehitriny?|Jesosy|Mikaela olona|Petera|Paoly|Hebreo 4:14|3"),
Q("Inona no atao hoe fitoerana masina any an-danitra?|Toerana iasan'i Jesosy ho Mpisoronabe|Tempory eto an-tany|Fiangonana|Jerosalema vaovao ihany|Hebreo 8:2|3"),
Q("Inona no fiverenan'i Jesosy faharoa?|Hita maso, re, ary manerantany|Miafina|Ara-panahy ihany|Efa nitranga 1844|Apokalypsy 1:7|3"),
Q("Firy taona no hanjakan'ny olo-masina miaraka amin'i Kristy?|1000 taona|100 taona|7 taona|40 taona|Apokalypsy 20:4|3"),
Q("Oviana no nifarana ny 2300 andro araka ny Advantista?|1844|1798|538|1260|Daniela 8:14|4"),
Q("Inona no nanomboka tamin'ny 1844?|Fitsarana fanadihadiana|Fiverenan'i Jesosy|Fahataperan'ny Sabata|Fanorenana tempoly|Daniela 7:10|4"),
Q("Firy taona ny 1260 andro amin'ny faminaniana?|1260 taona|42 taona|3 taona sy tapany ara-bakiteny ihany|2300 taona|Apokalypsy 12:6|4"),
Q("Taona inona no nanombohan'ny 1260 taona araka ny Advantista?|538|1798|1844|31|Daniela 7:25|4"),
Q("Taona inona no nifaranan'ny 1260 taona?|1798|1844|538|1517|Apokalypsy 13:3|4"),
Q("Iza no tandroka kely ao amin'ny Daniela 7?|Fahefana ara-pivavahana nanova fotoana sy lalàna|Grika|Persia|Babylona|Daniela 7:25|4"),
Q("Inona no biby voalohany ao amin'ny Daniela 7?|Liona manana elatra voromahery|Bera|Leoparda|Biby mahatahotra|Daniela 7:4|4"),
Q("Inona no biby fahatelo ao amin'ny Daniela 7?|Leoparda manana elatra 4|Bera|Liona|Ondrilahy|Daniela 7:6|4"),
Q("Iza no osilahy ao amin'ny Daniela 8?|Grika|Persia|Roma|Babylona|Daniela 8:21|4"),
Q("Iza no ondrilahy ao amin'ny Daniela 8?|Media sy Persia|Grika|Roma|Egypta|Daniela 8:20|4"),
Q("Inona no anaran'ny mpaminany vehivavy Advantista?|Ellen G. White|Estera|Debora|Ana|Fanomezam-pahasoavan'ny faminaniana|4"),
Q("Inona no boky nosoratan'i Ellen White momba ny fiainan'i Jesosy?|Ilay Fitiavana Mandresy (Desire of Ages)|Patriarka sy Mpaminany|Ady Ifanandrinana Lehibe|Asan'ny Apostoly|Desire of Ages|4"),
Q("Inona no andry finoana Advantista?|Sabata, fitoerana masina, fiverenan'i Jesosy|Alahady sy afo mandrakizay|Batisa zazakely|Fifidianana papa|Andry finoana|4"),
Q("Araka ny Genesisy 2:7, inona no lasa fanahy velona?|Vovoka + fofonaina avy amin'Andriamanitra|Fanahy tsy mety maty misaraka|Anjely|Saina ihany|Genesisy 2:7|4"),
Q("Inona no karama ny ota?|Fahafatesana|Fijaliana mandrakizay|Fahaverezana vola|Aretina|Romana 6:23|4"),
Q("Firy herinandro ny faminaniana ao amin'ny Daniela 9?|70 herinandro|7 herinandro|62 herinandro|2300 herinandro|Daniela 9:24|5"),
Q("Taona inona no nanombohan'ny 70 herinandro?|457 talohan'i Kristy|538|1844|31|Daniela 9:25|5"),
Q("Inona no nitranga tamin'ny taona 31 taorian'i Kristy?|Voahombo Jesosy|Teraka Jesosy|Natao batisa Jesosy|Rava Jerosalema|Daniela 9:27|5"),
Q("Taona inona no nanaovana batisa an'i Jesosy araka ny faminaniana?|27 taorian'i Kristy|31|34|29|Lioka 3:1|5"),
Q("Inona no nitranga tamin'ny 34 taorian'i Kristy?|Nitora-bato Stefana, nifarana ny 70 herinandro|Voahombo Jesosy|Niakatra Jesosy|Pentekosta|Asa 7|5"),
Q("Iza no Mikaela ao amin'ny Daniela 12:1 araka ny Advantista?|Jesosy Kristy|Anjely noforonina|Gabriela|Mosesy|Daniela 12:1|5"),
Q("Inona no fitsanganana voalohany?|Fitsanganan'ny olo-marina amin'ny fiverenan'i Jesosy|Fitsanganan'ny ratsy fanahy|Fitsanganan'i Mosesy ihany|Fahaterahana indray|Apokalypsy 20:5|5"),
Q("Inona no fahafatesana faharoa?|Faharinganana farany ao amin'ny farihy afo|Torimaso voalohany|Aretina|Fisarahana amin'Andriamanitra vetivety|Apokalypsy 20:14|5"),
Q("Firy ny isan'ny voaisy tombo-kase ao amin'ny Apokalypsy 7?|144000|12000|1000|7000|Apokalypsy 7:4|5"),
Q("Inona no tombo-kasen'Andriamanitra?|Sabata sy Fanahy Masina|Marika hita maso eo amin'ny handrina|Anarana fiangonana|Batisa|Ezekiela 20:12|5"),
Q("Inona no anaran'ny renivohitra vaovao?|Jerosalema Vaovao|Babylona|Ziona taloha|Betela|Apokalypsy 21:2|5"),
Q("Firy ny vavahadin'i Jerosalema Vaovao?|12|4|7|3|Apokalypsy 21:12|5"),
Q("Inona no hazo eo afovoan'ny paradisa vaovao?|Hazon'aina|Hazo fahalalana|Hazo oliva|Hazo sedera|Apokalypsy 22:2|5"),
Q("Iza no nilaza hoe: Indro, avy faingana Aho?|Jesosy|Jaona|Anjely|Paoly|Apokalypsy 22:12|5"),
Q("Inona no hafatra farany ao amin'ny Baiboly?|Fahasoavan'i Jesosy ho aminareo|Matahora ny bibidia|Sabata ihany|Fitsarana ihany|Apokalypsy 22:21|5"))
 val books=listOf("Genesisy","Eksodosy","Levitikosy","Nomery","Deoteronomia","Josoa","Mpitsara","Rota","1 Samoela","2 Samoela","1 Mpanjaka","2 Mpanjaka","1 Tantara","2 Tantara","Ezra","Nehemia","Estera","Joba","Salamo","Ohabolana","Mpitoriteny","Tononkira","Isaia","Jeremia","Fitomaniana","Ezekiela","Daniela","Hosea","Joela","Amosa","Obadia","Jona","Mika","Nahoma","Habakoka","Zefania","Hagay","Zakaria","Malakia","Matio","Marka","Lioka","Jaona","Asan'ny Apostoly","Romana","1 Korintiana","2 Korintiana","Galatiana","Efesiana","Filipiana","Kolosiana","1 Tesaloniana","2 Tesaloniana","1 Timoty","2 Timoty","Titosy","Filemona","Hebreo","Jakoba","1 Petera","2 Petera","1 Jaona","2 Jaona","3 Jaona","Joda","Apokalypsy")
 val bank:List<Q> by lazy{ val g=mutableListOf<Q>()
  for(i in books.indices){ val wrong=books.filterIndexed{j,_->j!=i}.shuffled(java.util.Random(i*31L)).take(3)
   g.add(Q("Inona no boky faha-${i+1} ao amin'ny Baiboly?|${books[i]}|${wrong[0]}|${wrong[1]}|${wrong[2]}|Filaharan'ny boky|${if(i<20)1 else if(i<40)2 else 3}"))
   if(i<books.size-1){val w2=books.filter{it!=books[i+1]&&it!=books[i]}.shuffled(java.util.Random(i*57L)).take(3)
    g.add(Q("Inona no boky manaraka ny ${books[i]}?|${books[i+1]}|${w2[0]}|${w2[1]}|${w2[2]}|Filaharan'ny boky|${if(i<20)2 else 3}"))}}
  base+g }
 lateinit var root:LinearLayout;lateinit var prefs:SharedPreferences;var music:MediaPlayer?=null
 var level=1;var index=0;var score=0;var lives=3;var correctCount=0;var streak=0;var current=listOf<Q>();var timer:CountDownTimer?=null;var timeLeft=30
 val navy=Color.parseColor("#050B2E");val gold=Color.parseColor("#FFC400");val gold2=Color.parseColor("#FF8F00");val blue=Color.parseColor("#0D2E9E");val card=Color.parseColor("#08194F");val white=Color.WHITE
 fun grad(c1:Int,c2:Int,r:Float=36f,stroke:Boolean=true):GradientDrawable{val d=GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,intArrayOf(c1,c2));d.cornerRadius=r;if(stroke)d.setStroke(4,gold);return d}
 fun tv(t:String,s:Float,c:Int=white,b:Boolean=false):TextView{val v=TextView(this);v.text=t;v.textSize=s;v.setTextColor(c);if(b)v.typeface=Typeface.DEFAULT_BOLD;v.gravity=Gravity.CENTER;v.setShadowLayer(6f,0f,3f,Color.BLACK);return v}
 fun btn(t:String,goldBtn:Boolean=false):Button{val b=Button(this);b.text=t;b.textSize=16f;b.setTextColor(if(goldBtn)navy else white);b.typeface=Typeface.DEFAULT_BOLD;b.isAllCaps=false;b.elevation=18f
  b.background=if(goldBtn)grad(Color.parseColor("#FFE082"),gold2,60f) else grad(Color.parseColor("#1565FF"),blue,60f)
  val lp=LinearLayout.LayoutParams(-1,104);lp.setMargins(6,7,6,7);b.layoutParams=lp;b.setOnClickListener{playSound("click")};return b}
 fun img(name:String,h:Int):ImageView{val v=ImageView(this);v.setImageResource(resources.getIdentifier(name,"drawable",packageName));v.scaleType=ImageView.ScaleType.CENTER_CROP;v.layoutParams=LinearLayout.LayoutParams(-1,h);return v}
 fun anim(v:View){v.alpha=0f;v.translationY=70f;v.animate().alpha(1f).translationY(0f).setDuration(500).start()}
 fun playSound(n:String){if(!prefs.getBoolean("sound",true))return;try{val mp=MediaPlayer.create(this,resources.getIdentifier(n,"raw",packageName));mp.setOnCompletionListener{it.release()};mp.start()}catch(e:Exception){}}
 fun startMusic(){if(!prefs.getBoolean("music",true))return;if(music==null){music=MediaPlayer.create(this,R.raw.music);music?.isLooping=true;music?.setVolume(0.35f,0.35f)};music?.start()}
 override fun onPause(){super.onPause();music?.pause()}
 override fun onResume(){super.onResume();if(::prefs.isInitialized)startMusic()}
 override fun onCreate(s:Bundle?){super.onCreate(s);prefs=getSharedPreferences("quiz",MODE_PRIVATE)
  val sc=ScrollView(this);sc.setBackgroundColor(navy);root=LinearLayout(this);root.orientation=LinearLayout.VERTICAL;root.setPadding(28,12,28,16);sc.addView(root);setContentView(sc);splash()}
 fun clear(){timer?.cancel();root.removeAllViews()}
 fun splash(){clear();val v=img("splash",760);v.scaleType=ImageView.ScaleType.CENTER_CROP;root.addView(v)
  root.addView(tv("QUIZ BAIBOLY",20f,gold,true));root.addView(tv("Advantista",44f,white,true));root.addView(tv("Mitombo amin'ny fahalalana ny Tenin'Andriamanitra",16f,Color.LTGRAY))
  val bar=ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.isIndeterminate=true;bar.indeterminateTintList=android.content.res.ColorStateList.valueOf(gold);root.addView(bar)
  v.alpha=0f;v.scaleX=0.7f;v.scaleY=0.7f;v.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(1200).withEndAction{v.animate().scaleX(1.06f).scaleY(1.06f).setDuration(700).start()}.start()
  Handler(Looper.getMainLooper()).postDelayed({startMusic();home()},2300)}
 fun bottomNav(){val row=LinearLayout(this);row.orientation=LinearLayout.HORIZONTAL;row.background=grad(card,navy,40f);row.setPadding(8,10,8,10)
  val items=listOf("🏠\nAccueil" to {home()},"📊\nStatistiques" to {stats()},"⚙️\nParamètres" to {settings()},"ℹ️\nÀ propos" to {about()})
  for((t,act) in items){val v=tv(t,13f,white,true);v.layoutParams=LinearLayout.LayoutParams(0,-2,1f);v.setOnClickListener{playSound("click");act()};row.addView(v)}
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,16,0,0);row.layoutParams=lp;root.addView(row)}

 fun header(big:Boolean):LinearLayout{val h=LinearLayout(this);h.orientation=LinearLayout.VERTICAL;h.gravity=Gravity.CENTER
  h.background=grad(Color.parseColor("#0D47C9"),navy,40f);h.elevation=18f;h.setPadding(20,if(big)22 else 12,20,if(big)22 else 12)
  if(big){h.addView(tv("🏆   📖   🔥",30f,gold,true))
   val badge=tv("★  QUIZ BAIBOLY  ★",17f,navy,true);badge.background=grad(Color.parseColor("#FFE082"),gold2,50f);badge.setPadding(36,8,36,8)
   val blp=LinearLayout.LayoutParams(-2,-2);blp.gravity=Gravity.CENTER;blp.setMargins(0,10,0,2);badge.layoutParams=blp;h.addView(badge)
   h.addView(tv("Advantista",44f,white,true))
   h.addView(tv("Mitombo amin'ny fahalalana ny Tenin'Andriamanitra",14f,Color.parseColor("#BBDEFB")))}
  else{h.addView(tv("📖  Quiz Baiboly Advantista  🔥",21f,white,true))}
  return h}
 fun home(){clear();val best=prefs.getInt("best",0);val unlocked=prefs.getInt("unlocked",1)
  root.addView(header(true))
  val info=LinearLayout(this);info.orientation=LinearLayout.HORIZONTAL;info.background=grad(card,navy,36f);info.setPadding(12,16,12,16)
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,14,0,10);info.layoutParams=lp
  info.addView(tv("🏆 Best Score\n$best",17f,gold,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  info.addView(tv("🔓 Niveau\n$unlocked / 50",17f,white,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  info.addView(tv("❓ Fanontaniana\n${bank.size}+",17f,white,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  root.addView(info)
  val play=btn("▶   MILALAO  •  Niveau $unlocked",true);play.setOnClickListener{start(unlocked)};root.addView(play)
  root.addView(tv("✦  SAFIDIO NY NIVEAU  ✦",15f,gold,true).apply{setPadding(0,16,0,8)})
  var row:LinearLayout?=null
  for(i in 1..50){if((i-1)%5==0){row=LinearLayout(this);row!!.orientation=LinearLayout.HORIZONTAL;root.addView(row)}
   val stars=prefs.getInt("stars$i",0);val b=Button(this);b.text=if(i<=unlocked)"$i\n"+"★".repeat(stars) else "🔒";b.textSize=16f
   b.setTextColor(if(i<=unlocked)navy else white);b.typeface=Typeface.DEFAULT_BOLD;b.elevation=14f
   b.background=if(i<=unlocked)grad(Color.parseColor("#FFE082"),gold2,30f) else grad(Color.parseColor("#123A8F"),card,30f)
   val p=LinearLayout.LayoutParams(0,74,1f);p.setMargins(5,5,5,5);b.layoutParams=p
   b.setOnClickListener{playSound("click");if(i<=unlocked)start(i) else Toast.makeText(this,"🔒 Vitao aloha ny niveau teo aloha (70% farafahakeliny)",Toast.LENGTH_SHORT).show()}
   row!!.addView(b)}
  root.addView(tv("\n🎯 Mila 70% marina farafahakeliny vao misokatra ny niveau manaraka",14f,gold,true))
  bottomNav();anim(root)}
 fun start(l:Int){level=l;index=0;score=0;lives=3;correctCount=0;streak=0
  val diff=when{l<=10->1;l<=20->2;l<=30->3;l<=40->4;else->5}
  // Partition tsy miverina: niveau tsirairay maka bloc hafa, ary shuffle vaovao isaky ny milalao
  val pool=bank.filter{it.diff==diff}
  val offset=((l-1)%10)*10
  val ordered=pool.drop(offset)+pool.take(offset)
  current=ordered.take(10).shuffled() // ordre miova isaky ny averina
  showQ()}
 fun showQ(){clear();if(index>=current.size){result();return};val q=current[index]
  root.addView(header(false))
  val top=LinearLayout(this);top.orientation=LinearLayout.HORIZONTAL;top.gravity=Gravity.CENTER_VERTICAL
  val homeB=btn("🏠 Accueil",true);homeB.layoutParams=LinearLayout.LayoutParams(0,84,1f);homeB.setOnClickListener{home()};top.addView(homeB)
  top.addView(tv("Niveau $level  •  ${index+1}/10",17f,gold,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1.4f)})
  val setB=btn("⚙️");setB.layoutParams=LinearLayout.LayoutParams(0,84,0.55f);setB.setOnClickListener{settings()};top.addView(setB);root.addView(top)
  val bar=ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.max=10;bar.progress=index+1;bar.progressTintList=android.content.res.ColorStateList.valueOf(gold);root.addView(bar)
  val stats=tv("",17f,white,true);stats.setPadding(0,8,0,8);root.addView(stats)
  fun upd(){stats.text="⭐ Score: $score    ❤️ $lives    ⏱ $timeLeft    ✅ $correctCount/10"}
  val cardV=LinearLayout(this);cardV.orientation=LinearLayout.VERTICAL;cardV.background=grad(Color.parseColor("#0D2E9E"),card,40f);cardV.elevation=20f;cardV.setPadding(28,30,28,30);root.addView(cardV)
  cardV.addView(tv(q.text,21f,white,true))
  var answered=false;timeLeft=30;upd()
  timer=object:CountDownTimer(30000,1000){override fun onTick(ms:Long){timeLeft=(ms/1000).toInt();upd()}
   override fun onFinish(){if(!answered){answered=true;lives--;streak=0;playSound("wrong");feedback(false,q,stats)}}}.start()
  val letters=listOf("A","B","C","D");val opts=(q.wrong+q.correct).shuffled()
  opts.forEachIndexed{i,opt->val b=btn("${letters[i]}    $opt");b.gravity=Gravity.CENTER_VERTICAL
   b.setOnClickListener{if(answered)return@setOnClickListener;answered=true;timer?.cancel();val ok=opt==q.correct
    if(ok){correctCount++;streak++;score+=100+timeLeft*2+(if(streak>=3)50 else 0);b.background=grad(Color.parseColor("#35D07F"),Color.parseColor("#0B7A3E"),60f);playSound("correct")}
    else{lives--;streak=0;b.background=grad(Color.parseColor("#FF6B6B"),Color.parseColor("#B71C1C"),60f);playSound("wrong")
     // aseho maitso ny valiny marina
     for(j in 0 until root.childCount){val c=root.getChildAt(j);if(c is Button&&c.text.toString().endsWith(q.correct))c.background=grad(Color.parseColor("#35D07F"),Color.parseColor("#0B7A3E"),60f)}}
    upd();feedback(ok,q,stats)};root.addView(b)}
  anim(root)}
 fun feedback(ok:Boolean,q:Q,stats:TextView){
  val msg=when{ok&&streak>=5->"🔥 Mahagaga! $streak misesy! +50 bonus";ok&&streak==3->"⭐ Tsara an! 3 misesy! +50 bonus";ok&&streak==4->"✨ Tena mahay! 4 misesy!";ok->"✅ Marina!";else->"❌ Diso. Valiny: ${q.correct}"}
  val f=tv(msg+"\n📖 ${q.ref}",19f,if(ok)Color.parseColor("#4ADE80") else Color.parseColor("#F87171"),true)
  f.background=grad(card,navy,32f);f.setPadding(20,16,20,16)
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(6,10,6,6);f.layoutParams=lp;root.addView(f)
  if(ok&&streak>=3){val stars=tv("⭐ ✨ 🌟 ✨ ⭐",34f,gold,true);root.addView(stars)
   stars.scaleX=0.3f;stars.scaleY=0.3f;stars.animate().scaleX(1.25f).scaleY(1.25f).rotation(6f).setDuration(450).withEndAction{stars.animate().scaleX(1f).scaleY(1f).rotation(-6f).setDuration(350).start()}.start()
   playSound("correct")}
  f.alpha=0f;f.translationY=40f;f.animate().alpha(1f).translationY(0f).setDuration(300).start()
  Handler(Looper.getMainLooper()).postDelayed({index++;showQ()},if(ok)1700L else 2800L)}
 fun result(){clear();val percent=correctCount*10;val passed=percent>=70
  val best=prefs.getInt("best",0);val unlocked=prefs.getInt("unlocked",1)
  prefs.edit().putInt("played",prefs.getInt("played",0)+10).putInt("correctTotal",prefs.getInt("correctTotal",0)+correctCount).apply()
  if(score>best)prefs.edit().putInt("best",score).apply()
  val stars=when{percent>=100->3;percent>=90->2;percent>=70->1;else->0}
  if(stars>prefs.getInt("stars$level",0))prefs.edit().putInt("stars$level",stars).apply()
  if(passed&&level>=unlocked&&level<50)prefs.edit().putInt("unlocked",level+1).apply()
  root.addView(tv(if(passed)"🏆" else "💪",64f,gold,true));root.addView(tv(if(passed)"Arahabaina!" else "Tsy mbola tratra",36f,white,true))
  root.addView(tv("★".repeat(stars)+"☆".repeat(3-stars),40f,gold,true))
  val c=LinearLayout(this);c.orientation=LinearLayout.VERTICAL;c.background=grad(card,navy,40f);c.setPadding(30,40,30,40)
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,36,0,26);c.layoutParams=lp
  c.addView(tv("Valiny marina",16f,Color.LTGRAY));c.addView(tv("$correctCount / 10   =   $percent%",34f,if(passed)Color.parseColor("#4ADE80") else Color.parseColor("#F87171"),true))
  c.addView(tv(if(passed)"✅ Tafita ny 70% ilaina" else "🎯 Mila 70% (7/10) vao misokatra ny niveau manaraka",16f,gold,true))
  c.addView(tv("Score: $score    🏆 Best: ${maxOf(best,score)}",18f,white,true));root.addView(c)
  if(passed&&level<50){val n=btn("▶ Niveau ${level+1}",true);n.setOnClickListener{start(level+1)};root.addView(n)}
  val r=btn("↻ Averina ity niveau ity");r.setOnClickListener{start(level)};root.addView(r)
  val h=btn("🏠 Accueil");h.setOnClickListener{home()};root.addView(h);anim(root)}
 fun stats(){clear();root.addView(tv("📊 Statistiques",32f,white,true))
  val played=prefs.getInt("played",0);val corr=prefs.getInt("correctTotal",0);val pct=if(played>0)corr*100/played else 0
  root.addView(tv("\n🏆 Best Score: ${prefs.getInt("best",0)}\n\n🔓 Niveau misokatra: ${prefs.getInt("unlocked",1)} / 50\n\n❓ Fanontaniana voavaly: $played\n\n✅ Marina: $corr  ($pct%)\n\n📚 Fanontaniana ao anaty jeu: ${bank.size}",20f,white,true))
  val h=btn("🏠 Accueil",true);h.setOnClickListener{home()};root.addView(h);bottomNav()}
 fun settings(){clear();root.addView(tv("⚙️ Paramètres",32f,white,true))
  val m=btn(if(prefs.getBoolean("music",true))"🎵 Music de fond: ON" else "🔇 Music de fond: OFF",true)
  m.setOnClickListener{val v=!prefs.getBoolean("music",true);prefs.edit().putBoolean("music",v).apply();if(v)startMusic() else music?.pause();settings()};root.addView(m)
  val s=btn(if(prefs.getBoolean("sound",true))"🔊 Feo click/valiny: ON" else "🔇 Feo click/valiny: OFF",true)
  s.setOnClickListener{prefs.edit().putBoolean("sound",!prefs.getBoolean("sound",true)).apply();settings()};root.addView(s)
  val h=btn("🏠 Accueil");h.setOnClickListener{home()};root.addView(h);bottomNav()}
 fun about(){clear();root.addView(img("splash",420));root.addView(tv("Quiz SDA",34f,white,true))
  root.addView(tv("\nQuiz Baiboly ho an'ny Advantista Mitandrina ny Andro Fahafito.\n\n50 niveaux • ${bank.size} fanontaniana\nMila 70% vao miakatra niveau.\n\nMitombo amin'ny fahalalana ny Tenin'Andriamanitra.",18f,Color.LTGRAY))
  val h=btn("🏠 Accueil",true);h.setOnClickListener{home()};root.addView(h);bottomNav()}
}
