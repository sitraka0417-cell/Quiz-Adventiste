
package com.sitraka.fihirana
import android.animation.*
import android.content.*
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.os.*
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.min

data class Q(val raw:String){ val p=raw.split("|"); val text=p[0]; val correct=p[1]; val wrong=listOf(p[2],p[3],p[4]); val ref=p[5]; val diff=p[6].toInt() }

class MainActivity:AppCompatActivity(){
 val bank=listOf(Q("Andro fahafiry no Sabata araka ny Baiboly?|Andro fahafito|Andro voalohany|Andro fahadimy|Andro fahenina|Eksodosy 20:10|1"),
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
 lateinit var root:LinearLayout; lateinit var prefs:SharedPreferences
 var level=1; var index=0; var score=0; var lives=3; var current=listOf<Q>(); var timer:CountDownTimer?=null; var timeLeft=30
 val navy=Color.parseColor("#0B1026"); val gold=Color.parseColor("#F5C542"); val card=Color.parseColor("#1B2342"); val white=Color.WHITE
 fun bg(c:Int,r:Float=28f):GradientDrawable{val d=GradientDrawable();d.setColor(c);d.cornerRadius=r;return d}
 fun tv(t:String,s:Float,c:Int=white,b:Boolean=false):TextView{val v=TextView(this);v.text=t;v.textSize=s;v.setTextColor(c);if(b)v.typeface=Typeface.DEFAULT_BOLD;v.gravity=Gravity.CENTER;return v}
 fun btn(t:String,c:Int=gold,tc:Int=navy):Button{val b=Button(this);b.text=t;b.textSize=17f;b.setTextColor(tc);b.typeface=Typeface.DEFAULT_BOLD;b.background=bg(c,40f);b.isAllCaps=false;val lp=LinearLayout.LayoutParams(-1,150);lp.setMargins(0,14,0,14);b.layoutParams=lp;return b}
 fun anim(v:View){v.alpha=0f;v.translationY=60f;v.animate().alpha(1f).translationY(0f).setDuration(450).start()}
 override fun onCreate(s:Bundle?){super.onCreate(s);prefs=getSharedPreferences("quiz",MODE_PRIVATE)
  val sc=ScrollView(this);sc.setBackgroundColor(navy);root=LinearLayout(this);root.orientation=LinearLayout.VERTICAL;root.setPadding(48,64,48,64);sc.addView(root);setContentView(sc);home()}
 fun clear(){timer?.cancel();root.removeAllViews()}
 fun home(){clear();val best=prefs.getInt("best",0);val unlocked=prefs.getInt("unlocked",1)
  root.addView(tv("✦  QUIZ BAIBOLY  ✦",15f,gold,true))
  root.addView(tv("Advantista",42f,white,true));root.addView(tv("Mitombo amin'ny fahalalana ny Tenin'Andriamanitra",16f,Color.LTGRAY))
  val info=LinearLayout(this);info.orientation=LinearLayout.HORIZONTAL;info.gravity=Gravity.CENTER;info.background=bg(card);info.setPadding(20,30,20,30)
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,40,0,20);info.layoutParams=lp
  info.addView(tv("🏆 Best Score\n$best",18f,gold,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  info.addView(tv("🔓 Niveau\n$unlocked / 50",18f,white,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  info.addView(tv("❓ Fanontaniana\n${bank.size}+",18f,white,true).apply{layoutParams=LinearLayout.LayoutParams(0,-2,1f)})
  root.addView(info)
  val play=btn("▶  MILALAO  •  Niveau $unlocked");play.setOnClickListener{start(unlocked)};root.addView(play)
  root.addView(tv("SAFIDIO NY NIVEAU",14f,gold,true).apply{setPadding(0,36,0,16)})
  var row:LinearLayout?=null
  for(i in 1..50){ if((i-1)%5==0){row=LinearLayout(this);row!!.orientation=LinearLayout.HORIZONTAL;root.addView(row)}
   val b=Button(this);b.text=if(i<=unlocked)"$i" else "🔒";b.setTextColor(if(i<=unlocked)navy else white);b.typeface=Typeface.DEFAULT_BOLD
   b.background=bg(if(i<=unlocked)gold else card,24f);val p=LinearLayout.LayoutParams(0,130,1f);p.setMargins(8,8,8,8);b.layoutParams=p
   b.setOnClickListener{if(i<=unlocked)start(i) else Toast.makeText(this,"Vitao aloha ny niveau teo aloha",Toast.LENGTH_SHORT).show()}
   row!!.addView(b)}
  root.addView(tv("\nNiveau 1-10 Mora  •  11-20 Antonony\n21-30 Advantista  •  31-40 Lalina  •  41-50 Mpampianatra",14f,Color.LTGRAY))
  anim(root)}
 fun start(l:Int){level=l;index=0;score=0;lives=3
  val diff=when{l<=10->1;l<=20->2;l<=30->3;l<=40->4;else->5}
  val pool=bank.filter{it.diff==diff}.shuffled(java.util.Random(l*999L))
  val extra=bank.filter{it.diff!=diff}.shuffled(java.util.Random(l*77L))
  current=(pool+extra).take(10);showQ()}
 fun showQ(){clear();if(index>=current.size||lives<=0){result();return}
  val q=current[index]
  root.addView(tv("NIVEAU $level   •   ${index+1} / ${current.size}",14f,gold,true))
  val bar=ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.max=current.size;bar.progress=index+1;bar.progressTintList=android.content.res.ColorStateList.valueOf(gold);root.addView(bar)
  val stats=tv("⭐ Score: $score      ❤️ $lives      ⏱ 30",17f,white,true);stats.setPadding(0,24,0,24);root.addView(stats)
  val cardView=LinearLayout(this);cardView.orientation=LinearLayout.VERTICAL;cardView.background=bg(card,36f);cardView.setPadding(36,48,36,48);root.addView(cardView)
  cardView.addView(tv(q.text,24f,white,true))
  val opts=(q.wrong+q.correct).shuffled(java.util.Random((level*100+index).toLong()))
  var answered=false
  timeLeft=30;timer=object:CountDownTimer(30000,1000){override fun onTick(ms:Long){timeLeft=(ms/1000).toInt();stats.text="⭐ Score: $score      ❤️ $lives      ⏱ $timeLeft"}
   override fun onFinish(){if(!answered){answered=true;lives--;feedback(false,q,stats)}}}.start()
  opts.forEach{opt->val b=btn(opt,Color.parseColor("#28315E"),white);b.gravity=Gravity.CENTER
   b.setOnClickListener{if(answered)return@setOnClickListener;answered=true;timer?.cancel()
    val ok=opt==q.correct;if(ok){score+=100+timeLeft*2;b.background=bg(Color.parseColor("#1E9E5A"),40f)}else{lives--;b.background=bg(Color.parseColor("#D64545"),40f)}
    b.animate().scaleX(1.04f).scaleY(1.04f).setDuration(160).withEndAction{b.animate().scaleX(1f).scaleY(1f).start()}.start()
    feedback(ok,q,stats)};root.addView(b)}
  anim(root)}
 fun feedback(ok:Boolean,q:Q,stats:TextView){stats.text="⭐ Score: $score      ❤️ $lives"
  val f=tv(if(ok)"✅ Marina!" else "❌ Diso. Valiny: ${q.correct}",20f,if(ok)Color.parseColor("#4ADE80") else Color.parseColor("#F87171"),true);f.setPadding(0,28,0,8);root.addView(f)
  root.addView(tv("📖 ${q.ref}",16f,gold,true))
  val next=btn(if(index==current.size-1||lives<=0)"Jereo ny vokatra →" else "Manaraka →");next.setOnClickListener{index++;showQ()};root.addView(next);anim(f)}
 fun result(){clear();val best=prefs.getInt("best",0);val unlocked=prefs.getInt("unlocked",1)
  val passed=lives>0
  if(score>best)prefs.edit().putInt("best",score).apply()
  if(passed&&level>=unlocked&&level<50)prefs.edit().putInt("unlocked",level+1).apply()
  root.addView(tv(if(passed)"🏆" else "💪",64f,gold,true))
  root.addView(tv(if(passed)"Arahabaina!" else "Aza kivy!",36f,white,true))
  root.addView(tv("Niveau $level vita",18f,Color.LTGRAY))
  val c=LinearLayout(this);c.orientation=LinearLayout.VERTICAL;c.background=bg(card,36f);c.setPadding(30,40,30,40)
  val lp=LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,40,0,30);c.layoutParams=lp
  c.addView(tv("Score-nao",16f,Color.LTGRAY));c.addView(tv("$score",44f,gold,true))
  c.addView(tv("🏆 Best Score: ${maxOf(best,score)}",18f,white,true));root.addView(c)
  if(passed&&level<50){val n=btn("▶ Niveau ${level+1}");n.setOnClickListener{start(level+1)};root.addView(n)}
  val r=btn("↻ Averina ity niveau ity",card,white);r.setOnClickListener{start(level)};root.addView(r)
  val h=btn("🏠 Fandraisana",card,white);h.setOnClickListener{home()};root.addView(h);anim(root)}
}
