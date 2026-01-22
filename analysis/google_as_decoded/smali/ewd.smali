.class public final Lewd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/util/Map;

.field public static final b:Lj$/time/Duration;

.field public static final c:Lj$/time/Duration;

.field public static final d:Lj$/time/Duration;

.field public static final e:Lj$/time/Duration;

.field public static final f:Lj$/time/Duration;

.field public static final g:Lj$/time/Duration;

.field public static final h:Llgq;

.field public static final i:Llgq;

.field public static final j:Llgq;

.field public static final k:Llgq;

.field public static final l:Ljava/util/List;

.field public static final m:[Locg;

.field public static final n:Ljava/util/regex/Pattern;

.field public static final o:Ljava/util/List;

.field public static final p:Ljava/util/List;

.field public static final q:Ljava/util/List;

.field public static final r:Ljava/util/List;

.field public static final s:Ljava/util/List;

.field public static final t:Ljava/util/List;

.field public static final u:Ljava/util/List;

.field public static final v:Ljava/util/List;

.field public static final w:Ljava/util/Set;

.field public static final x:Ljava/util/Set;

.field public static final y:Ljava/util/List;

.field public static final z:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 99

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [Locb;

    .line 3
    .line 4
    new-instance v2, Locb;

    .line 5
    .line 6
    const-string v3, "echo_pref_key_all_apps_suggestions_enabled"

    .line 7
    .line 8
    const-string v4, "home"

    .line 9
    .line 10
    invoke-direct {v2, v3, v4}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    aput-object v2, v1, v3

    .line 15
    .line 16
    new-instance v2, Locb;

    .line 17
    .line 18
    const-string v4, "echo_pref_key_hotseat_suggestions_enabled"

    .line 19
    .line 20
    const-string v5, "hotseat"

    .line 21
    .line 22
    invoke-direct {v2, v4, v5}, Locb;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    aput-object v2, v1, v4

    .line 27
    .line 28
    invoke-static {v1}, Lobr;->D([Locb;)Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sput-object v1, Lewd;->a:Ljava/util/Map;

    .line 33
    .line 34
    const-string v1, "com.chrome.dev"

    .line 35
    .line 36
    const-string v2, "com.google.android.apps.chrome"

    .line 37
    .line 38
    const-string v5, "com.android.chrome"

    .line 39
    .line 40
    const-string v6, "com.chrome.canary"

    .line 41
    .line 42
    const-string v7, "com.chrome.beta"

    .line 43
    .line 44
    filled-new-array {v5, v6, v7, v1, v2}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    const-string v1, "com.google.android.apps.wellbeing"

    .line 52
    .line 53
    const-string v2, "com.google.android.googlequicksearchbox"

    .line 54
    .line 55
    const-string v6, "com.google.android.apps.search.assistant.verticals.ambient.standalone"

    .line 56
    .line 57
    const-string v7, "com.google.android.gms"

    .line 58
    .line 59
    const-string v8, "com.google.android.deskclock"

    .line 60
    .line 61
    filled-new-array {v2, v6, v7, v8, v1}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    const-wide/16 v1, 0x6

    .line 69
    .line 70
    invoke-static {v1, v2}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "ofHours(...)"

    .line 75
    .line 76
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v1, Lewd;->b:Lj$/time/Duration;

    .line 80
    .line 81
    const-wide/16 v6, 0xc

    .line 82
    .line 83
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v1, Lewd;->c:Lj$/time/Duration;

    .line 91
    .line 92
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sput-object v1, Lewd;->d:Lj$/time/Duration;

    .line 100
    .line 101
    const-wide/16 v6, 0x5

    .line 102
    .line 103
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sput-object v1, Lewd;->e:Lj$/time/Duration;

    .line 111
    .line 112
    const-wide/16 v6, 0x18

    .line 113
    .line 114
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v1, Lewd;->f:Lj$/time/Duration;

    .line 122
    .line 123
    invoke-static {v6, v7}, Lj$/time/Duration;->ofHours(J)Lj$/time/Duration;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    sput-object v1, Lewd;->g:Lj$/time/Duration;

    .line 131
    .line 132
    const-string v1, "widgets"

    .line 133
    .line 134
    const-string v2, "widgets_hub"

    .line 135
    .line 136
    invoke-static {v1, v2}, Llgq;->n(Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "of(...)"

    .line 141
    .line 142
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    sput-object v1, Lewd;->h:Llgq;

    .line 146
    .line 147
    const-string v27, "com.google.android.apps.tachyon"

    .line 148
    .line 149
    const-string v28, "com.google.android.apps.docs"

    .line 150
    .line 151
    const-string v9, "com.google.android.youtube"

    .line 152
    .line 153
    const-string v10, "com.google.android.talk"

    .line 154
    .line 155
    const-string v11, "com.spotify.music"

    .line 156
    .line 157
    const-string v12, "com.google.android.apps.photos"

    .line 158
    .line 159
    const-string v13, "com.google.android.GoogleCamera"

    .line 160
    .line 161
    const-string v14, "com.pinterest"

    .line 162
    .line 163
    const-string v15, "com.amazon.mShop.android.shopping"

    .line 164
    .line 165
    const-string v16, "com.google.android.deskclock"

    .line 166
    .line 167
    const-string v17, "com.google.android.music"

    .line 168
    .line 169
    const-string v18, "com.google.android.keep"

    .line 170
    .line 171
    const-string v19, "com.android.vending"

    .line 172
    .line 173
    const-string v20, "com.netflix.mediaclient"

    .line 174
    .line 175
    const-string v21, "com.google.android.contacts"

    .line 176
    .line 177
    const-string v22, "com.android.settings"

    .line 178
    .line 179
    const-string v23, "com.google.android.calculator"

    .line 180
    .line 181
    const-string v24, "com.google.android.calendar"

    .line 182
    .line 183
    const-string v25, "com.google.android.apps.maps"

    .line 184
    .line 185
    const-string v26, "com.google.android.apps.docs.editors.docs"

    .line 186
    .line 187
    filled-new-array/range {v9 .. v28}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v41

    .line 191
    const-string v39, "com.microsoft.office.outlook"

    .line 192
    .line 193
    const-string v40, "com.google.android.dialer"

    .line 194
    .line 195
    const-string v29, "com.whatsapp"

    .line 196
    .line 197
    const-string v30, "com.facebook.katana"

    .line 198
    .line 199
    const-string v31, "com.instagram.android"

    .line 200
    .line 201
    const-string v32, "com.google.android.apps.messaging"

    .line 202
    .line 203
    const-string v33, "com.snapchat.android"

    .line 204
    .line 205
    const-string v34, "com.android.chrome"

    .line 206
    .line 207
    const-string v35, "com.zhiliaoapp.musically"

    .line 208
    .line 209
    const-string v36, "com.twitter.android"

    .line 210
    .line 211
    const-string v37, "com.facebook.orca"

    .line 212
    .line 213
    const-string v38, "com.google.android.gm"

    .line 214
    .line 215
    invoke-static/range {v29 .. v41}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    sput-object v1, Lewd;->i:Llgq;

    .line 223
    .line 224
    const-string v22, "com.musicplayer.playermusic"

    .line 225
    .line 226
    const-string v23, "com.bose.monet"

    .line 227
    .line 228
    const-string v9, "jp.linecorp.linemusic.android"

    .line 229
    .line 230
    const-string v10, "com.stitcher.app"

    .line 231
    .line 232
    const-string v11, "deezer.android.app"

    .line 233
    .line 234
    const-string v12, "tunein.player"

    .line 235
    .line 236
    const-string v13, "com.aspiro.tidal"

    .line 237
    .line 238
    const-string v14, "jp.musicbox.music.download.musicfm.free"

    .line 239
    .line 240
    const-string v15, "com.sonos.acr"

    .line 241
    .line 242
    const-string v16, "com.ultimateguitar.tabs"

    .line 243
    .line 244
    const-string v17, "com.shaiban.audioplayer.mplayer"

    .line 245
    .line 246
    const-string v18, "com.media.bestrecorder.audiorecorder"

    .line 247
    .line 248
    const-string v19, "com.bsbportal.music"

    .line 249
    .line 250
    const-string v20, "com.gaana"

    .line 251
    .line 252
    const-string v21, "com.gugu.music"

    .line 253
    .line 254
    filled-new-array/range {v9 .. v23}, [Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v36

    .line 258
    const-string v34, "com.google.android.music"

    .line 259
    .line 260
    const-string v35, "com.bbc.sounds"

    .line 261
    .line 262
    const-string v24, "com.spotify.music"

    .line 263
    .line 264
    const-string v25, "com.google.android.apps.youtube.music"

    .line 265
    .line 266
    const-string v26, "com.amazon.mp3"

    .line 267
    .line 268
    const-string v27, "com.pandora.android"

    .line 269
    .line 270
    const-string v28, "com.google.android.apps.podcasts"

    .line 271
    .line 272
    const-string v29, "com.shazam.android"

    .line 273
    .line 274
    const-string v30, "com.soundcloud.android"

    .line 275
    .line 276
    const-string v31, "com.apple.android.music"

    .line 277
    .line 278
    const-string v32, "com.clearchannel.iheartradio.controller"

    .line 279
    .line 280
    const-string v33, "com.sirius"

    .line 281
    .line 282
    invoke-static/range {v24 .. v36}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    sput-object v1, Lewd;->j:Llgq;

    .line 290
    .line 291
    const-string v20, "bbc.iplayer.android"

    .line 292
    .line 293
    const-string v21, "com.xfinity.cloudtvr"

    .line 294
    .line 295
    const-string v9, "com.google.android.videos"

    .line 296
    .line 297
    const-string v10, "com.crunchyroll.crunchyroid"

    .line 298
    .line 299
    const-string v11, "jp.hamitv.hamiand1"

    .line 300
    .line 301
    const-string v12, "jp.radiko.Player"

    .line 302
    .line 303
    const-string v13, "com.google.android.apps.youtube.creator"

    .line 304
    .line 305
    const-string v14, "tv.abema"

    .line 306
    .line 307
    const-string v15, "org.videolan.vlc"

    .line 308
    .line 309
    const-string v16, "jp.co.yahoo.gyao.android.app"

    .line 310
    .line 311
    const-string v17, "in.startv.hotstar"

    .line 312
    .line 313
    const-string v18, "com.plexapp.android"

    .line 314
    .line 315
    const-string v19, "com.mxtech.videoplayer.ad"

    .line 316
    .line 317
    filled-new-array/range {v9 .. v21}, [Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v34

    .line 321
    const-string v32, "com.google.android.apps.youtube.unplugged"

    .line 322
    .line 323
    const-string v33, "com.imgur.mobile"

    .line 324
    .line 325
    const-string v22, "com.google.android.youtube"

    .line 326
    .line 327
    const-string v23, "com.netflix.mediaclient"

    .line 328
    .line 329
    const-string v24, "com.amazon.avod.thirdpartyclient"

    .line 330
    .line 331
    const-string v25, "com.hulu.plus"

    .line 332
    .line 333
    const-string v26, "com.disney.disneyplus"

    .line 334
    .line 335
    const-string v27, "com.ss.android.ugc.trill"

    .line 336
    .line 337
    const-string v28, "com.imdb.mobile"

    .line 338
    .line 339
    const-string v29, "com.roku.remote"

    .line 340
    .line 341
    const-string v30, "com.hbo.hbonow"

    .line 342
    .line 343
    const-string v31, "com.google.android.apps.youtube.kids"

    .line 344
    .line 345
    invoke-static/range {v22 .. v34}, Llgq;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Llgq;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    invoke-static {v1, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    sput-object v1, Lewd;->k:Llgq;

    .line 353
    .line 354
    const-string v26, "com.skype.raider"

    .line 355
    .line 356
    const-string v27, "jp.softbank.mb.plusmessage"

    .line 357
    .line 358
    const-string v9, "com.google.android.dialer"

    .line 359
    .line 360
    const-string v10, "com.google.android.apps.messaging"

    .line 361
    .line 362
    const-string v11, "com.whatsapp"

    .line 363
    .line 364
    const-string v12, "com.facebook.orca"

    .line 365
    .line 366
    const-string v13, "jp.naver.line.android"

    .line 367
    .line 368
    const-string v14, "com.discord"

    .line 369
    .line 370
    const-string v15, "com.verizon.messaging.vzmsgs"

    .line 371
    .line 372
    const-string v16, "org.telegram.messenger"

    .line 373
    .line 374
    const-string v17, "org.thoughtcrime.securesms"

    .line 375
    .line 376
    const-string v18, "com.google.android.apps.tachyon"

    .line 377
    .line 378
    const-string v19, "com.google.android.talk"

    .line 379
    .line 380
    const-string v20, "com.viber.voip"

    .line 381
    .line 382
    const-string v21, "com.groupme.android"

    .line 383
    .line 384
    const-string v22, "com.tencent.mm"

    .line 385
    .line 386
    const-string v23, "us.zoom.videomeetings"

    .line 387
    .line 388
    const-string v24, "com.google.android.apps.dynamite"

    .line 389
    .line 390
    const-string v25, "com.google.android.apps.googlevoice"

    .line 391
    .line 392
    filled-new-array/range {v9 .. v27}, [Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 397
    .line 398
    .line 399
    const-string v1, "search"

    .line 400
    .line 401
    const-string v2, "share"

    .line 402
    .line 403
    const-string v6, "smartspace"

    .line 404
    .line 405
    filled-new-array {v6, v1, v2}, [Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    sput-object v1, Lewd;->l:Ljava/util/List;

    .line 414
    .line 415
    const/16 v1, 0x14

    .line 416
    .line 417
    new-array v1, v1, [Locg;

    .line 418
    .line 419
    new-instance v2, Locg;

    .line 420
    .line 421
    const/4 v6, 0x4

    .line 422
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 423
    .line 424
    .line 425
    move-result-object v7

    .line 426
    const-wide v9, 0x401b4fdf3b645a1dL    # 6.828

    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 432
    .line 433
    .line 434
    move-result-object v9

    .line 435
    invoke-direct {v2, v5, v7, v9}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    aput-object v2, v1, v3

    .line 439
    .line 440
    new-instance v2, Locg;

    .line 441
    .line 442
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    const-wide v9, 0x403d73f7ced91687L    # 29.453

    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    const-string v9, "com.google.android.apps.messaging"

    .line 456
    .line 457
    invoke-direct {v2, v9, v3, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    aput-object v2, v1, v4

    .line 461
    .line 462
    new-instance v2, Locg;

    .line 463
    .line 464
    const-wide v4, 0x403d4ac083126e98L    # 29.292

    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 470
    .line 471
    .line 472
    move-result-object v4

    .line 473
    const-string v5, "com.google.android.dialer"

    .line 474
    .line 475
    invoke-direct {v2, v5, v3, v4}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 476
    .line 477
    .line 478
    aput-object v2, v1, v0

    .line 479
    .line 480
    new-instance v2, Locg;

    .line 481
    .line 482
    const/16 v4, 0x41

    .line 483
    .line 484
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    const-wide v10, 0x403c85604189374cL    # 28.521

    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 494
    .line 495
    .line 496
    move-result-object v5

    .line 497
    const-string v10, "com.facebook.katana"

    .line 498
    .line 499
    invoke-direct {v2, v10, v4, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 500
    .line 501
    .line 502
    const/4 v4, 0x3

    .line 503
    aput-object v2, v1, v4

    .line 504
    .line 505
    new-instance v2, Locg;

    .line 506
    .line 507
    const-wide v4, 0x403cb3b645a1cac1L    # 28.702

    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    const-string v5, "com.android.vending"

    .line 517
    .line 518
    invoke-direct {v2, v5, v3, v4}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    aput-object v2, v1, v6

    .line 522
    .line 523
    new-instance v2, Locg;

    .line 524
    .line 525
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    const-wide v4, 0x403d6c49ba5e353fL    # 29.423

    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 535
    .line 536
    .line 537
    move-result-object v4

    .line 538
    const-string v5, "com.google.android.gm"

    .line 539
    .line 540
    invoke-direct {v2, v5, v0, v4}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    const/4 v4, 0x5

    .line 544
    aput-object v2, v1, v4

    .line 545
    .line 546
    new-instance v2, Locg;

    .line 547
    .line 548
    const/16 v4, 0x4f

    .line 549
    .line 550
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    const-wide v5, 0x403cf22d0e560419L    # 28.946

    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 560
    .line 561
    .line 562
    move-result-object v5

    .line 563
    const-string v6, "com.whatsapp"

    .line 564
    .line 565
    invoke-direct {v2, v6, v4, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 566
    .line 567
    .line 568
    const/4 v4, 0x6

    .line 569
    aput-object v2, v1, v4

    .line 570
    .line 571
    new-instance v2, Locg;

    .line 572
    .line 573
    const-wide v5, 0x403cf916872b020cL    # 28.973

    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    const-string v6, "com.google.android.youtube"

    .line 583
    .line 584
    invoke-direct {v2, v6, v0, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 585
    .line 586
    .line 587
    const/4 v0, 0x7

    .line 588
    aput-object v2, v1, v0

    .line 589
    .line 590
    new-instance v2, Locg;

    .line 591
    .line 592
    const-wide v5, 0x403bf7ced916872bL    # 27.968

    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 598
    .line 599
    .line 600
    move-result-object v5

    .line 601
    const-string v6, "com.android.settings"

    .line 602
    .line 603
    invoke-direct {v2, v6, v3, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 604
    .line 605
    .line 606
    const/16 v5, 0x8

    .line 607
    .line 608
    aput-object v2, v1, v5

    .line 609
    .line 610
    new-instance v2, Locg;

    .line 611
    .line 612
    const/16 v5, 0x31

    .line 613
    .line 614
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    const-wide v10, 0x403caa7ef9db22d1L    # 28.666

    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 624
    .line 625
    .line 626
    move-result-object v6

    .line 627
    const-string v10, "com.instagram.android"

    .line 628
    .line 629
    invoke-direct {v2, v10, v5, v6}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 630
    .line 631
    .line 632
    const/16 v5, 0x9

    .line 633
    .line 634
    aput-object v2, v1, v5

    .line 635
    .line 636
    new-instance v2, Locg;

    .line 637
    .line 638
    const-wide v5, 0x403cf020c49ba5e3L    # 28.938

    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 644
    .line 645
    .line 646
    move-result-object v5

    .line 647
    const-string v6, "com.google.android.GoogleCamera"

    .line 648
    .line 649
    invoke-direct {v2, v6, v3, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 650
    .line 651
    .line 652
    const/16 v5, 0xa

    .line 653
    .line 654
    aput-object v2, v1, v5

    .line 655
    .line 656
    new-instance v2, Locg;

    .line 657
    .line 658
    const-wide v5, 0x403cc353f7ced917L    # 28.763

    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 664
    .line 665
    .line 666
    move-result-object v5

    .line 667
    const-string v6, "com.google.android.apps.photos"

    .line 668
    .line 669
    invoke-direct {v2, v6, v7, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 670
    .line 671
    .line 672
    const/16 v5, 0xb

    .line 673
    .line 674
    aput-object v2, v1, v5

    .line 675
    .line 676
    new-instance v2, Locg;

    .line 677
    .line 678
    const/16 v5, 0x28

    .line 679
    .line 680
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    const-wide v6, 0x403c97ced916872bL    # 28.593

    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 690
    .line 691
    .line 692
    move-result-object v6

    .line 693
    const-string v7, "com.facebook.orca"

    .line 694
    .line 695
    invoke-direct {v2, v7, v5, v6}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 696
    .line 697
    .line 698
    const/16 v5, 0xc

    .line 699
    .line 700
    aput-object v2, v1, v5

    .line 701
    .line 702
    new-instance v2, Locg;

    .line 703
    .line 704
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 705
    .line 706
    .line 707
    move-result-object v0

    .line 708
    const-wide v5, 0x403cd26e978d4fdfL    # 28.822

    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    const-string v6, "jp.naver.line.android"

    .line 718
    .line 719
    invoke-direct {v2, v6, v0, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 720
    .line 721
    .line 722
    const/16 v0, 0xd

    .line 723
    .line 724
    aput-object v2, v1, v0

    .line 725
    .line 726
    new-instance v0, Locg;

    .line 727
    .line 728
    const/16 v2, 0x33

    .line 729
    .line 730
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 731
    .line 732
    .line 733
    move-result-object v2

    .line 734
    const-wide v5, 0x403c55810624dd2fL    # 28.334

    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 740
    .line 741
    .line 742
    move-result-object v5

    .line 743
    const-string v6, "com.snapchat.android"

    .line 744
    .line 745
    invoke-direct {v0, v6, v2, v5}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 746
    .line 747
    .line 748
    const/16 v2, 0xe

    .line 749
    .line 750
    aput-object v0, v1, v2

    .line 751
    .line 752
    new-instance v0, Locg;

    .line 753
    .line 754
    const-wide v5, 0x403db020c49ba5e3L    # 29.688

    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 760
    .line 761
    .line 762
    move-result-object v2

    .line 763
    invoke-direct {v0, v8, v3, v2}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 764
    .line 765
    .line 766
    const/16 v2, 0xf

    .line 767
    .line 768
    aput-object v0, v1, v2

    .line 769
    .line 770
    new-instance v0, Locg;

    .line 771
    .line 772
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    const-wide v3, 0x403cbfbe76c8b439L    # 28.749

    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    const-string v4, "com.microsoft.office.outlook"

    .line 786
    .line 787
    invoke-direct {v0, v4, v2, v3}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 788
    .line 789
    .line 790
    const/16 v2, 0x10

    .line 791
    .line 792
    aput-object v0, v1, v2

    .line 793
    .line 794
    new-instance v0, Locg;

    .line 795
    .line 796
    const/16 v2, 0x2c

    .line 797
    .line 798
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 799
    .line 800
    .line 801
    move-result-object v2

    .line 802
    const-wide v3, 0x403cfb22d0e56042L    # 28.981

    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 808
    .line 809
    .line 810
    move-result-object v3

    .line 811
    const-string v4, "com.spotify.music"

    .line 812
    .line 813
    invoke-direct {v0, v4, v2, v3}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 814
    .line 815
    .line 816
    const/16 v2, 0x11

    .line 817
    .line 818
    aput-object v0, v1, v2

    .line 819
    .line 820
    new-instance v0, Locg;

    .line 821
    .line 822
    const/16 v2, 0x59

    .line 823
    .line 824
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    const-wide v3, 0x403cd22d0e560419L    # 28.821

    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 834
    .line 835
    .line 836
    move-result-object v3

    .line 837
    const-string v4, "com.twitter.android"

    .line 838
    .line 839
    invoke-direct {v0, v4, v2, v3}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 840
    .line 841
    .line 842
    const/16 v2, 0x12

    .line 843
    .line 844
    aput-object v0, v1, v2

    .line 845
    .line 846
    new-instance v0, Locg;

    .line 847
    .line 848
    const/16 v2, 0x3d

    .line 849
    .line 850
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 851
    .line 852
    .line 853
    move-result-object v2

    .line 854
    const-wide v3, 0x403ca1cac083126fL    # 28.632

    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 860
    .line 861
    .line 862
    move-result-object v3

    .line 863
    const-string v4, "com.zhiliaoapp.musically"

    .line 864
    .line 865
    invoke-direct {v0, v4, v2, v3}, Locg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 866
    .line 867
    .line 868
    const/16 v2, 0x13

    .line 869
    .line 870
    aput-object v0, v1, v2

    .line 871
    .line 872
    sput-object v1, Lewd;->m:[Locg;

    .line 873
    .line 874
    sget-object v0, Lewe;->c:Lewe;

    .line 875
    .line 876
    iget-object v0, v0, Lewe;->t:Ljava/lang/String;

    .line 877
    .line 878
    sget-object v1, Lewe;->b:Lewe;

    .line 879
    .line 880
    iget-object v1, v1, Lewe;->t:Ljava/lang/String;

    .line 881
    .line 882
    new-instance v2, Ljava/lang/StringBuilder;

    .line 883
    .line 884
    const-string v3, "^("

    .line 885
    .line 886
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 890
    .line 891
    .line 892
    const-string v0, "|"

    .line 893
    .line 894
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 895
    .line 896
    .line 897
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 898
    .line 899
    .line 900
    const-string v0, ")/(\\d+)/(\\[(\\d),(\\d)])/(\\[(\\d),(\\d)])$"

    .line 901
    .line 902
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 903
    .line 904
    .line 905
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v0

    .line 909
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 910
    .line 911
    .line 912
    move-result-object v0

    .line 913
    const-string v1, "compile(...)"

    .line 914
    .line 915
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 916
    .line 917
    .line 918
    sput-object v0, Lewd;->n:Ljava/util/regex/Pattern;

    .line 919
    .line 920
    const-string v38, "com.gbwhatsapp"

    .line 921
    .line 922
    const-string v39, "com.microsoft.teams"

    .line 923
    .line 924
    const-string v10, "com.whatsapp"

    .line 925
    .line 926
    const-string v11, "com.google.android.apps.messaging"

    .line 927
    .line 928
    const-string v12, "com.google.android.gm"

    .line 929
    .line 930
    const-string v13, "com.facebook.orca"

    .line 931
    .line 932
    const-string v14, "jp.naver.line.android"

    .line 933
    .line 934
    const-string v15, "com.instagram.android"

    .line 935
    .line 936
    const-string v16, "org.telegram.messenger"

    .line 937
    .line 938
    const-string v17, "com.facebook.katana"

    .line 939
    .line 940
    const-string v18, "com.google.android.apps.photos"

    .line 941
    .line 942
    const-string v19, "com.google.android.apps.docs"

    .line 943
    .line 944
    const-string v20, "com.microsoft.office.outlook"

    .line 945
    .line 946
    const-string v21, "com.snapchat.android"

    .line 947
    .line 948
    const-string v22, "com.verizon.messaging.vzmsgs"

    .line 949
    .line 950
    const-string v23, "com.whatsapp.w4b"

    .line 951
    .line 952
    const-string v24, "com.google.android.apps.dynamite"

    .line 953
    .line 954
    const-string v25, "com.discord"

    .line 955
    .line 956
    const-string v26, "org.thoughtcrime.securesms"

    .line 957
    .line 958
    const-string v27, "com.google.android.keep"

    .line 959
    .line 960
    const-string v28, "com.twitter.android"

    .line 961
    .line 962
    const-string v29, "com.ideashower.readitlater.pro"

    .line 963
    .line 964
    const-string v30, "com.viber.voip"

    .line 965
    .line 966
    const-string v31, "com.yahoo.mobile.client.android.mail"

    .line 967
    .line 968
    const-string v32, "com.android.bluetooth"

    .line 969
    .line 970
    const-string v33, "com.tencent.mm"

    .line 971
    .line 972
    const-string v34, "com.Slack"

    .line 973
    .line 974
    const-string v35, "com.pinterest"

    .line 975
    .line 976
    const-string v36, "com.android.bips"

    .line 977
    .line 978
    const-string v37, "com.niksoftware.snapseed"

    .line 979
    .line 980
    filled-new-array/range {v10 .. v39}, [Ljava/lang/String;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 985
    .line 986
    .line 987
    move-result-object v0

    .line 988
    sput-object v0, Lewd;->o:Ljava/util/List;

    .line 989
    .line 990
    const-string v23, "jp.naver.line.android"

    .line 991
    .line 992
    const-string v24, "com.google.android.apps.messaging"

    .line 993
    .line 994
    const-string v10, "com.kakao.talk"

    .line 995
    .line 996
    const-string v11, "com.google.android.gm"

    .line 997
    .line 998
    const-string v12, "com.nhn.android.band"

    .line 999
    .line 1000
    const-string v13, "com.instagram.android"

    .line 1001
    .line 1002
    const-string v14, "com.google.android.apps.photos"

    .line 1003
    .line 1004
    const-string v15, "com.google.android.apps.docs"

    .line 1005
    .line 1006
    const-string v16, "net.daum.android.daum"

    .line 1007
    .line 1008
    const-string v17, "com.facebook.katana"

    .line 1009
    .line 1010
    const-string v18, "com.kakao.story"

    .line 1011
    .line 1012
    const-string v19, "com.nhn.android.navercafe"

    .line 1013
    .line 1014
    const-string v20, "com.whatsapp"

    .line 1015
    .line 1016
    const-string v21, "com.facebook.orca"

    .line 1017
    .line 1018
    const-string v22, "org.telegram.messenger"

    .line 1019
    .line 1020
    filled-new-array/range {v10 .. v24}, [Ljava/lang/String;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v0

    .line 1024
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v0

    .line 1028
    sput-object v0, Lewd;->p:Ljava/util/List;

    .line 1029
    .line 1030
    const-string v22, "com.google.android.gm"

    .line 1031
    .line 1032
    const-string v23, "org.telegram.messenger"

    .line 1033
    .line 1034
    const-string v10, "com.tencent.mm"

    .line 1035
    .line 1036
    const-string v11, "com.tencent.mobileqq"

    .line 1037
    .line 1038
    const-string v12, "com.alibaba.android.rimet"

    .line 1039
    .line 1040
    const-string v13, "com.xingin.xhs"

    .line 1041
    .line 1042
    const-string v14, "cn.wps.moffice_eng"

    .line 1043
    .line 1044
    const-string v15, "com.sina.weibo"

    .line 1045
    .line 1046
    const-string v16, "com.zhihu.android"

    .line 1047
    .line 1048
    const-string v17, "com.mt.mtxx.mtxx"

    .line 1049
    .line 1050
    const-string v18, "com.meitu.meiyancamera"

    .line 1051
    .line 1052
    const-string v19, "cn.soulapp.android"

    .line 1053
    .line 1054
    const-string v20, "com.benqu.wuta"

    .line 1055
    .line 1056
    const-string v21, "com.google.android.apps.messaging"

    .line 1057
    .line 1058
    filled-new-array/range {v10 .. v23}, [Ljava/lang/String;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v0

    .line 1062
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v0

    .line 1066
    sput-object v0, Lewd;->q:Ljava/util/List;

    .line 1067
    .line 1068
    const-string v21, "com.twitter.android"

    .line 1069
    .line 1070
    const-string v22, "in.mohalla.sharechat"

    .line 1071
    .line 1072
    const-string v10, "com.whatsapp"

    .line 1073
    .line 1074
    const-string v11, "com.google.android.gm"

    .line 1075
    .line 1076
    const-string v12, "com.whatsapp.w4b"

    .line 1077
    .line 1078
    const-string v13, "com.instagram.android"

    .line 1079
    .line 1080
    const-string v14, "com.facebook.katana"

    .line 1081
    .line 1082
    const-string v15, "com.google.android.apps.photos"

    .line 1083
    .line 1084
    const-string v16, "com.google.android.apps.docs"

    .line 1085
    .line 1086
    const-string v17, "com.google.android.apps.messaging"

    .line 1087
    .line 1088
    const-string v18, "com.facebook.orca"

    .line 1089
    .line 1090
    const-string v19, "org.telegram.messenger"

    .line 1091
    .line 1092
    const-string v20, "com.snapchat.android"

    .line 1093
    .line 1094
    filled-new-array/range {v10 .. v22}, [Ljava/lang/String;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v0

    .line 1098
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0

    .line 1102
    sput-object v0, Lewd;->r:Ljava/util/List;

    .line 1103
    .line 1104
    const-string v22, "com.discord"

    .line 1105
    .line 1106
    const-string v23, "ru.yandex.mail"

    .line 1107
    .line 1108
    const-string v10, "com.whatsapp"

    .line 1109
    .line 1110
    const-string v11, "org.telegram.messenger"

    .line 1111
    .line 1112
    const-string v12, "com.vkontakte.android"

    .line 1113
    .line 1114
    const-string v13, "com.google.android.gm"

    .line 1115
    .line 1116
    const-string v14, "com.viber.voip"

    .line 1117
    .line 1118
    const-string v15, "com.instagram.android"

    .line 1119
    .line 1120
    const-string v16, "com.google.android.apps.messaging"

    .line 1121
    .line 1122
    const-string v17, "com.google.android.apps.photos"

    .line 1123
    .line 1124
    const-string v18, "com.google.android.apps.docs"

    .line 1125
    .line 1126
    const-string v19, "ru.mail.mailapp"

    .line 1127
    .line 1128
    const-string v20, "com.facebook.katana"

    .line 1129
    .line 1130
    const-string v21, "ru.ok.android"

    .line 1131
    .line 1132
    filled-new-array/range {v10 .. v23}, [Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v0

    .line 1136
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v0

    .line 1140
    sput-object v0, Lewd;->s:Ljava/util/List;

    .line 1141
    .line 1142
    const-string v21, "com.facebook.katana"

    .line 1143
    .line 1144
    const-string v22, "com.discord"

    .line 1145
    .line 1146
    const-string v10, "jp.naver.line.android"

    .line 1147
    .line 1148
    const-string v11, "com.google.android.apps.photos"

    .line 1149
    .line 1150
    const-string v12, "com.google.android.gm"

    .line 1151
    .line 1152
    const-string v13, "com.twitter.android"

    .line 1153
    .line 1154
    const-string v14, "com.google.android.apps.docs"

    .line 1155
    .line 1156
    const-string v15, "com.google.android.keep"

    .line 1157
    .line 1158
    const-string v16, "com.instagram.android"

    .line 1159
    .line 1160
    const-string v17, "com.google.android.apps.messaging"

    .line 1161
    .line 1162
    const-string v18, "com.whatsapp"

    .line 1163
    .line 1164
    const-string v19, "com.facebook.orca"

    .line 1165
    .line 1166
    const-string v20, "jp.softbank.mb.mail"

    .line 1167
    .line 1168
    filled-new-array/range {v10 .. v22}, [Ljava/lang/String;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v0

    .line 1172
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v0

    .line 1176
    sput-object v0, Lewd;->t:Ljava/util/List;

    .line 1177
    .line 1178
    const-string v22, "com.google.android.apps.messaging"

    .line 1179
    .line 1180
    const-string v23, "com.skype.raider"

    .line 1181
    .line 1182
    const-string v10, "jp.naver.line.android"

    .line 1183
    .line 1184
    const-string v11, "com.facebook.orca"

    .line 1185
    .line 1186
    const-string v12, "com.google.android.gm"

    .line 1187
    .line 1188
    const-string v13, "com.google.android.apps.docs"

    .line 1189
    .line 1190
    const-string v14, "com.tencent.mm"

    .line 1191
    .line 1192
    const-string v15, "com.whatsapp"

    .line 1193
    .line 1194
    const-string v16, "com.instagram.android"

    .line 1195
    .line 1196
    const-string v17, "com.google.android.apps.photos"

    .line 1197
    .line 1198
    const-string v18, "com.facebook.katana"

    .line 1199
    .line 1200
    const-string v19, "org.telegram.messenger"

    .line 1201
    .line 1202
    const-string v20, "com.discord"

    .line 1203
    .line 1204
    const-string v21, "com.google.android.keep"

    .line 1205
    .line 1206
    filled-new-array/range {v10 .. v23}, [Ljava/lang/String;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v0

    .line 1210
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v0

    .line 1214
    sput-object v0, Lewd;->u:Ljava/util/List;

    .line 1215
    .line 1216
    const-string v23, "de.gmx.mobile.android.mail"

    .line 1217
    .line 1218
    const-string v24, "com.microsoft.office.outlook"

    .line 1219
    .line 1220
    const-string v10, "com.whatsapp"

    .line 1221
    .line 1222
    const-string v11, "com.google.android.gm"

    .line 1223
    .line 1224
    const-string v12, "org.telegram.messenger"

    .line 1225
    .line 1226
    const-string v13, "org.thoughtcrime.securesms"

    .line 1227
    .line 1228
    const-string v14, "com.instagram.android"

    .line 1229
    .line 1230
    const-string v15, "com.facebook.orca"

    .line 1231
    .line 1232
    const-string v16, "com.google.android.apps.photos"

    .line 1233
    .line 1234
    const-string v17, "com.google.android.apps.docs"

    .line 1235
    .line 1236
    const-string v18, "ch.threema.app"

    .line 1237
    .line 1238
    const-string v19, "com.whatsapp.w4b"

    .line 1239
    .line 1240
    const-string v20, "com.facebook.katana"

    .line 1241
    .line 1242
    const-string v21, "com.google.android.apps.translate"

    .line 1243
    .line 1244
    const-string v22, "com.android.bluetooth"

    .line 1245
    .line 1246
    filled-new-array/range {v10 .. v24}, [Ljava/lang/String;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v0

    .line 1250
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v0

    .line 1254
    sput-object v0, Lewd;->v:Ljava/util/List;

    .line 1255
    .line 1256
    const-string v0, "org.thoughtcrime.securesms"

    .line 1257
    .line 1258
    filled-new-array {v9, v0}, [Ljava/lang/String;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v0

    .line 1262
    invoke-static {v0}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 1263
    .line 1264
    .line 1265
    move-result-object v0

    .line 1266
    sput-object v0, Lewd;->w:Ljava/util/Set;

    .line 1267
    .line 1268
    const-string v0, "com.samsung.android.messaging"

    .line 1269
    .line 1270
    filled-new-array {v9, v0}, [Ljava/lang/String;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v0

    .line 1274
    invoke-static {v0}, Lobr;->aW([Ljava/lang/Object;)Ljava/util/Set;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v0

    .line 1278
    sput-object v0, Lewd;->x:Ljava/util/Set;

    .line 1279
    .line 1280
    const-string v0, "com.google.android.deskclock/com.android.alarmclock.AnalogAppWidgetProvider"

    .line 1281
    .line 1282
    const-string v1, "com.google.android.apps.tasks/.features.widgetlarge.ListWidgetProvider"

    .line 1283
    .line 1284
    const-string v2, "com.google.android.deskclock/com.android.alarmclock.DigitalAppWidgetProvider"

    .line 1285
    .line 1286
    const-string v3, "com.google.android.keep/.homescreenwidget.MemoryAppWidgetProvider"

    .line 1287
    .line 1288
    const-string v4, "com.google.android.gm/.widget.GmailWidgetProvider"

    .line 1289
    .line 1290
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v0

    .line 1294
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1295
    .line 1296
    .line 1297
    const-string v23, "com.microsoft.office.outlook/com.acompli.acompli.InboxWidgetProvider"

    .line 1298
    .line 1299
    const-string v24, "com.google.android.apps.youtube.music/.player.widget.gm3.NowPlayingWidgetProvider"

    .line 1300
    .line 1301
    const-string v1, "com.google.android.deskclock/com.android.alarmclock.DigitalAppWidgetProvider"

    .line 1302
    .line 1303
    const-string v2, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.WeatherWidget_Receiver"

    .line 1304
    .line 1305
    const-string v3, "com.google.android.settings.intelligence/.modules.batterywidget.impl.BatteryAppWidgetProvider"

    .line 1306
    .line 1307
    const-string v4, "com.google.android.deskclock/com.android.alarmclock.AnalogAppWidgetProvider"

    .line 1308
    .line 1309
    const-string v5, "com.google.android.deskclock/com.android.alarmclock.DigitalCitiesAppWidgetProvider"

    .line 1310
    .line 1311
    const-string v6, "com.google.android.keep/.homescreenwidget.MemoryAppWidgetProvider"

    .line 1312
    .line 1313
    const-string v7, "com.duolingo/.streak.streakWidget.StreakWidgetProvider"

    .line 1314
    .line 1315
    const-string v8, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.FreeformWeatherWidget_Receiver"

    .line 1316
    .line 1317
    const-string v9, "com.google.android.apps.wellbeing/.widget.screentime.ScreenTimeWidgetProviderReceiver_Receiver"

    .line 1318
    .line 1319
    const-string v10, "com.google.android.gm/.widget.GmailWidgetProvider"

    .line 1320
    .line 1321
    const-string v11, "com.google.android.apps.photos/.widget.WidgetProvider"

    .line 1322
    .line 1323
    const-string v12, "com.whatsapp/.appwidget.WidgetProvider"

    .line 1324
    .line 1325
    const-string v13, "com.spotify.music/com.spotify.proactiveplatforms.npvwidget.NpvWidgetProvider"

    .line 1326
    .line 1327
    const-string v14, "com.google.android.apps.youtube.music/.player.widget.MusicWidgetProvider"

    .line 1328
    .line 1329
    const-string v15, "com.spotify.music/com.spotify.widget.widget.widgetimpl.SpotifyWidget"

    .line 1330
    .line 1331
    const-string v16, "com.google.android.contacts/com.google.android.apps.contacts.widget.singlecontact.SingleContactWidgetProvider"

    .line 1332
    .line 1333
    const-string v17, "com.locket.Locket/.Widget"

    .line 1334
    .line 1335
    const-string v18, "com.google.android.apps.tasks/.features.widgetlarge.ListWidgetProvider"

    .line 1336
    .line 1337
    const-string v19, "com.google.android.keep/com.google.android.apps.keep.ui.widgets.singlenote.SingleNoteWidgetProvider"

    .line 1338
    .line 1339
    const-string v20, "com.google.android.apps.photos/.widget.people.WidgetProviderPeoplePets"

    .line 1340
    .line 1341
    const-string v21, "com.google.android.apps.tycho/.receivers.DataUsageWidgetProvider"

    .line 1342
    .line 1343
    const-string v22, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.ambient.smartspace.widget.SmartspaceGlanceWidgetReceiver"

    .line 1344
    .line 1345
    filled-new-array/range {v1 .. v24}, [Ljava/lang/String;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v0

    .line 1349
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1350
    .line 1351
    .line 1352
    const-string v8, "com.google.android.keep/com.google.android.apps.keep.ui.widgets.singlenote.SingleNoteWidgetProvider"

    .line 1353
    .line 1354
    const-string v9, "com.google.android.googlequicksearchbox/com.google.android.apps.search.widgets.stocks.StocksWidgetReceiver"

    .line 1355
    .line 1356
    const-string v1, "com.google.android.deskclock/com.android.alarmclock.DigitalAppWidgetProvider"

    .line 1357
    .line 1358
    const-string v2, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.WeatherWidget_Receiver"

    .line 1359
    .line 1360
    const-string v3, "com.google.android.gm/.widget.GmailWidgetProvider"

    .line 1361
    .line 1362
    const-string v4, "com.google.android.calendar/com.android.calendar.widget.CalendarAppWidgetProvider"

    .line 1363
    .line 1364
    const-string v5, "com.google.android.apps.photos/com.google.android.apps.photos.widget.WidgetProvider"

    .line 1365
    .line 1366
    const-string v6, "com.spotify.music/com.spotify.proactiveplatforms.npvwidget.NpvWidgetProvider"

    .line 1367
    .line 1368
    const-string v7, "com.google.android.apps.magazines/com.google.apps.dots.android.newsstand.appwidget.NewsWidgetProvider"

    .line 1369
    .line 1370
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v0

    .line 1374
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1375
    .line 1376
    .line 1377
    const-string v10, "com.google.android.keep/com.google.android.apps.keep.ui.widgets.singlenote.SingleNoteWidgetProvider"

    .line 1378
    .line 1379
    const-string v11, "com.google.android.apps.chromecast.app/com.google.android.apps.chromecast.app.appwidget.favorites.FavoritesWidgetReceiver"

    .line 1380
    .line 1381
    const-string v1, "com.google.android.deskclock/com.android.deskclock.appwidgets.timerstarter.TimerStarterAppWidgetProvider"

    .line 1382
    .line 1383
    const-string v2, "com.google.android.calendar/com.android.calendar.widget.CalendarAppWidgetProvider"

    .line 1384
    .line 1385
    const-string v3, "com.google.android.gm/com.google.android.gm.widget.GmailWidgetProvider"

    .line 1386
    .line 1387
    const-string v4, "com.google.android.deskclock/com.android.alarmclock.DigitalAppWidgetProvider"

    .line 1388
    .line 1389
    const-string v5, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.WeatherWidget_Receiver"

    .line 1390
    .line 1391
    const-string v6, "com.google.android.apps.photos/com.google.android.apps.photos.widget.WidgetProvider"

    .line 1392
    .line 1393
    const-string v7, "com.google.android.apps.magazines/com.google.apps.dots.android.newsstand.appwidget.NewsWidgetProvider"

    .line 1394
    .line 1395
    const-string v8, "com.spotify.music/com.spotify.proactiveplatforms.npvwidget.NpvWidgetProvider"

    .line 1396
    .line 1397
    const-string v9, "com.google.android.googlequicksearchbox/com.google.android.apps.search.widgets.stocks.StocksWidgetReceiver"

    .line 1398
    .line 1399
    filled-new-array/range {v1 .. v11}, [Ljava/lang/String;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v0

    .line 1403
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v0

    .line 1407
    sput-object v0, Lewd;->y:Ljava/util/List;

    .line 1408
    .line 1409
    const-string v97, "com.google.android.apps.youtube.music/.player.widget.gm3.NowPlayingWidgetProvider"

    .line 1410
    .line 1411
    const-string v98, "com.google.android.apps.tycho/.receivers.DataUsageWidgetProvider"

    .line 1412
    .line 1413
    const-string v1, "com.myfitnesspal.android/com.myfitnesspal.dashboard.widget.CaloriesAppWidget"

    .line 1414
    .line 1415
    const-string v2, "com.myfitnesspal.android/com.myfitnesspal.dashboard.widget.MacronutrientsAppWidget"

    .line 1416
    .line 1417
    const-string v3, "com.spotify.music/com.spotify.widget.widget.widgetimpl.SpotifyWidget"

    .line 1418
    .line 1419
    const-string v4, "com.spotify.music/com.spotify.proactiveplatforms.npvwidget.NpvWidgetProvider"

    .line 1420
    .line 1421
    const-string v5, "com.shopify.mobile/com.shopify.mobile.widget.next.InsightsWidget"

    .line 1422
    .line 1423
    const-string v6, "com.duolingo/com.duolingo.streak.streakWidget.StreakWidgetProvider"

    .line 1424
    .line 1425
    const-string v7, "com.venmo/com.venmo.widget.qrcode.QrcVenmoMeWidgetProvider"

    .line 1426
    .line 1427
    const-string v8, "com.venmo/com.venmo.widget.qrcode.businessprofile.QrcBizProfileProvider"

    .line 1428
    .line 1429
    const-string v9, "org.npr.android.news/org.npr.widget.headlines.ui.HeadlinesWidgetReceiver"

    .line 1430
    .line 1431
    const-string v10, "com.snapchat.android/com.snap.widgets.core.BestFriendsWidgetProvider"

    .line 1432
    .line 1433
    const-string v11, "com.snapchat.android/com.snap.widgets.core.mapwidget.MapWidgetProvider"

    .line 1434
    .line 1435
    const-string v12, "com.whatsapp/com.whatsapp.appwidget.WidgetProvider"

    .line 1436
    .line 1437
    const-string v13, "com.shazam.android/com.shazam.popup.android.appwidget.WidgetProvider"

    .line 1438
    .line 1439
    const-string v14, "com.revolut.revolut/com.revolut.feature_account_widget.impl.AccountWidgetProvider"

    .line 1440
    .line 1441
    const-string v15, "com.revolut.revolut/com.revolut.feature.stock_widget.impl.StockWidgetProvider"

    .line 1442
    .line 1443
    const-string v16, "com.onepeloton.callisto/com.onepeloton.callisto.widgets.weeklystreak.StreaksWidgetReceiver"

    .line 1444
    .line 1445
    const-string v17, "com.adidas.app/com.adidas.widget.ShoeAppWidgetProvider"

    .line 1446
    .line 1447
    const-string v18, "com.calm.android/com.calm.android.widgets.DailyCalmWidget"

    .line 1448
    .line 1449
    const-string v19, "com.calm.android/com.calm.android.widgets.RecommendedSleepStoryWidget"

    .line 1450
    .line 1451
    const-string v20, "com.usaa.mobile.android.usaa/com.usaa.mobile.android.widget.corp.MyAccountsAppWidgetProvider"

    .line 1452
    .line 1453
    const-string v21, "com.lemonde.androidapp/com.lemonde.androidapp.widget.AppWidget4x1"

    .line 1454
    .line 1455
    const-string v22, "com.lemonde.androidapp/com.lemonde.androidapp.widget.AppWidget4x2"

    .line 1456
    .line 1457
    const-string v23, "com.espn.score_center/com.dtci.mobile.scores.widget.ScoresWidget"

    .line 1458
    .line 1459
    const-string v24, "com.washingtonpost.android/com.wapo.flagship.external.TabletWidget"

    .line 1460
    .line 1461
    const-string v25, "com.washingtonpost.android/com.wapo.flagship.external.DiscoverWidget"

    .line 1462
    .line 1463
    const-string v26, "com.nikkei.newspaper/com.nikkei.newsnext.widget.NewsWidgetProvider"

    .line 1464
    .line 1465
    const-string v27, "com.toi.reader.activities/com.toi.reader.app.features.widget.WidgetProvider"

    .line 1466
    .line 1467
    const-string v28, "com.evernote/com.evernote.widget.EvernoteNewWidgetProvider"

    .line 1468
    .line 1469
    const-string v29, "com.evernote/com.evernote.widget.EvernoteWidgetListProvider_1"

    .line 1470
    .line 1471
    const-string v30, "com.evernote/com.evernote.widget.EvernoteWidgetListProvider_2"

    .line 1472
    .line 1473
    const-string v31, "com.evernote/com.evernote.widget.EvernoteWidgetListProvider_3"

    .line 1474
    .line 1475
    const-string v32, "com.pandora.android/com.pandora.android.widget.Widget"

    .line 1476
    .line 1477
    const-string v33, "com.amazon.mp3/com.amazon.mp3.amp.widget.PlayerWidgetProvider"

    .line 1478
    .line 1479
    const-string v34, "com.facebook.katana/com.facebook.notifications.appwidget.MediumNotificationsWidgetProvider"

    .line 1480
    .line 1481
    const-string v35, "org.telegram.messenger/org.telegram.messenger.ChatsWidgetProvider"

    .line 1482
    .line 1483
    const-string v36, "org.telegram.messenger/org.telegram.messenger.ContactsWidgetProvider"

    .line 1484
    .line 1485
    const-string v37, "com.medium.reader/com.medium.android.donkey.widget.MediumAppWidgetProvider"

    .line 1486
    .line 1487
    const-string v38, "flipboard.app/flipboard.widget.FlipboardWidgetSmall"

    .line 1488
    .line 1489
    const-string v39, "flipboard.app/flipboard.widget.FlipboardWidgetMedium"

    .line 1490
    .line 1491
    const-string v40, "com.microsoft.office.outlook/com.acompli.acompli.AgendaWidgetProvider"

    .line 1492
    .line 1493
    const-string v41, "com.microsoft.office.outlook/com.acompli.acompli.InboxWidgetProvider"

    .line 1494
    .line 1495
    const-string v42, "com.todoist/com.todoist.appwidget.provider.ItemListAppWidgetProvider"

    .line 1496
    .line 1497
    const-string v43, "com.todoist/com.todoist.appwidget.provider.ProductivityAppWidgetProvider"

    .line 1498
    .line 1499
    const-string v44, "com.mmm.postit/com.mmm.postit.feature.widget.note.NoteWidgetProvider"

    .line 1500
    .line 1501
    const-string v45, "com.mmm.postit/com.mmm.postit.feature.widget.NotesWidgetProvider"

    .line 1502
    .line 1503
    const-string v46, "com.mmm.postit/com.mmm.postit.feature.widget.favorites.LargeFavoritesWidgetProvider"

    .line 1504
    .line 1505
    const-string v47, "com.mmm.postit/com.mmm.postit.feature.widget.board.BoardWidgetProvider"

    .line 1506
    .line 1507
    const-string v48, "com.accuweather.android/com.accuweather.android.widgets.AWAppWidgetProviderDark"

    .line 1508
    .line 1509
    const-string v49, "com.accuweather.android/com.accuweather.android.widgets.AWAppWidgetProvider3DayDark"

    .line 1510
    .line 1511
    const-string v50, "com.pinterest/com.pinterest.widget.SingleImageWidget"

    .line 1512
    .line 1513
    const-string v51, "notion.id/notion.local.id.widget.RecentsWidgetProvider"

    .line 1514
    .line 1515
    const-string v52, "notion.id/notion.local.id.widget.FavoritesWidgetProvider"

    .line 1516
    .line 1517
    const-string v53, "notion.id/notion.local.id.widget.PageWidgetProvider"

    .line 1518
    .line 1519
    const-string v54, "com.microsoft.bing/com.microsoft.clients.bing.widget.SearchBoxRoundedWidgetProvider"

    .line 1520
    .line 1521
    const-string v55, "com.readdle.spark/com.readdle.spark.widget.messageslist.AndroidWidgetMessagesListProvider"

    .line 1522
    .line 1523
    const-string v56, "com.readdle.spark/com.readdle.spark.widget.inboxsummary.AndroidWidgetInboxSummaryProvider"

    .line 1524
    .line 1525
    const-string v57, "com.google.android.gm/com.google.android.gm.widget.GmailWidgetProvider"

    .line 1526
    .line 1527
    const-string v58, "com.google.android.apps.tasks/com.google.android.apps.tasks.features.widgetlarge.ListWidgetProvider"

    .line 1528
    .line 1529
    const-string v59, "com.google.android.apps.docs/com.google.android.apps.docs.drive.widget.CakemixAppWidgetProvider"

    .line 1530
    .line 1531
    const-string v60, "com.google.android.apps.docs/com.google.android.apps.docs.drive.widget.suggestion.SuggestionAppWidgetProvider"

    .line 1532
    .line 1533
    const-string v61, "com.google.android.keep/com.google.android.keep.quickaddwidget.QuickAddWidgetProvider"

    .line 1534
    .line 1535
    const-string v62, "com.google.android.keep/com.google.android.keep.homescreenwidget.MemoryAppWidgetProvider"

    .line 1536
    .line 1537
    const-string v63, "com.google.android.keep/com.google.android.apps.keep.ui.widgets.singlenote.SingleNoteWidgetProvider"

    .line 1538
    .line 1539
    const-string v64, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.WeatherWidget_Receiver"

    .line 1540
    .line 1541
    const-string v65, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.snapshot.widgets.weather.FreeformWeatherWidget_Receiver"

    .line 1542
    .line 1543
    const-string v66, "com.google.android.googlequicksearchbox/com.google.android.apps.search.assistant.verticals.ambient.smartspace.widget.SmartspaceGlanceWidgetReceiver"

    .line 1544
    .line 1545
    const-string v67, "com.android.chrome/com.google.android.apps.chrome.appwidget.bookmarks.BookmarkThumbnailWidgetProvider"

    .line 1546
    .line 1547
    const-string v68, "com.android.chrome/org.chromium.chrome.browser.quickactionsearchwidget.QuickActionSearchWidgetProvider$QuickActionSearchWidgetProviderSearch"

    .line 1548
    .line 1549
    const-string v69, "com.google.android.youtube/com.google.android.apps.youtube.app.widget.YtSearchWidgetProvider"

    .line 1550
    .line 1551
    const-string v70, "com.google.android.videos/com.google.android.apps.googletv.app.presentation.widgets.toppicks.TopPicksWidgetReceiver"

    .line 1552
    .line 1553
    const-string v71, "com.google.android.apps.magazines/com.google.apps.dots.android.modules.appwidget.glance.GlanceNewsListWidgetReceiver"

    .line 1554
    .line 1555
    const-string v72, "com.google.android.apps.magazines/com.google.apps.dots.android.newsstand.appwidget.NewsWidgetProvider"

    .line 1556
    .line 1557
    const-string v73, "com.google.android.apps.cultural/com.google.android.apps.cultural.widget.ArtistOfTheDayWidgetProvider"

    .line 1558
    .line 1559
    const-string v74, "com.google.android.settings.intelligence/com.google.android.settings.intelligence.modules.batterywidget.impl.BatteryAppWidgetProvider"

    .line 1560
    .line 1561
    const-string v75, "com.google.android.apps.translate/com.google.android.apps.translate.appwidget.QuickActionsAppWidgetProvider"

    .line 1562
    .line 1563
    const-string v76, "com.google.android.apps.translate/com.google.android.apps.translate.appwidget.SavedHistoryAppWidgetProvider"

    .line 1564
    .line 1565
    const-string v77, "com.google.android.googlequicksearchbox/com.google.android.apps.search.widgets.stocks.StocksWidgetReceiver"

    .line 1566
    .line 1567
    const-string v78, "com.locket.Locket/com.locket.Locket.Widget"

    .line 1568
    .line 1569
    const-string v79, "com.google.android.apps.wellbeing/com.google.android.apps.wellbeing.widget.screentime.ScreenTimeWidgetProviderReceiver_Receiver"

    .line 1570
    .line 1571
    const-string v80, "com.google.android.contacts/com.google.android.apps.contacts.widget.favoritecontactsgrid.FavoriteContactsGridWidgetReceiver"

    .line 1572
    .line 1573
    const-string v81, "com.google.android.contacts/com.google.android.apps.contacts.widget.singlecontact.SingleContactWidgetProvider"

    .line 1574
    .line 1575
    const-string v82, "com.google.android.apps.photos/com.google.android.apps.photos.widget.people.WidgetProviderPeoplePets"

    .line 1576
    .line 1577
    const-string v83, "com.google.android.apps.photos/com.google.android.apps.photos.widget.WidgetProvider"

    .line 1578
    .line 1579
    const-string v84, "com.google.android.deskclock/com.android.alarmclock.AnalogAppWidgetProvider"

    .line 1580
    .line 1581
    const-string v85, "com.google.android.deskclock/com.android.alarmclock.StopwatchAppWidgetProvider"

    .line 1582
    .line 1583
    const-string v86, "com.google.android.deskclock/com.android.alarmclock.DigitalAppWidgetProvider"

    .line 1584
    .line 1585
    const-string v87, "com.google.android.deskclock/com.android.alarmclock.DigitalCitiesAppWidgetProvider"

    .line 1586
    .line 1587
    const-string v88, "com.duckduckgo.mobile.android/com.duckduckgo.widget.SearchAndFavoritesWidget"

    .line 1588
    .line 1589
    const-string v89, "com.duckduckgo.mobile.android/com.duckduckgo.widget.SearchWidgetLight"

    .line 1590
    .line 1591
    const-string v90, "com.sec.android.app.shealth/com.sec.android.app.shealth.widget.WalkMatePlainAppWidget"

    .line 1592
    .line 1593
    const-string v91, "com.sec.android.app.shealth/com.samsung.android.app.shealth.tracker.dailyactivity.widget.DaComplicationWidgetReceiver1x1"

    .line 1594
    .line 1595
    const-string v92, "com.sec.android.app.shealth/com.samsung.android.app.shealth.tracker.dailyactivity.widget.DaComplicationWidgetReceiver2x1"

    .line 1596
    .line 1597
    const-string v93, "com.sec.android.app.shealth/com.samsung.android.app.shealth.tracker.sleepWidget.SleepWidget"

    .line 1598
    .line 1599
    const-string v94, "com.fitbit.FitbitMobile/com.fitbit.widget.ui.PrimaryGoalWidgetProvider"

    .line 1600
    .line 1601
    const-string v95, "mark.via.gp/mark.via.widget.SearchWidgetProvider"

    .line 1602
    .line 1603
    const-string v96, "com.google.android.apps.youtube.music/.player.widget.MusicWidgetProvider"

    .line 1604
    .line 1605
    filled-new-array/range {v1 .. v98}, [Ljava/lang/String;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v0

    .line 1609
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1610
    .line 1611
    .line 1612
    move-result-object v0

    .line 1613
    sput-object v0, Lewd;->z:Ljava/util/List;

    .line 1614
    .line 1615
    const-string v0, "robin"

    .line 1616
    .line 1617
    const-string v1, "catwalk"

    .line 1618
    .line 1619
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 1620
    .line 1621
    .line 1622
    move-result-object v0

    .line 1623
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 1624
    .line 1625
    .line 1626
    return-void
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
.end method
