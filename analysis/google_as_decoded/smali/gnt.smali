.class final Lgnt;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field static final A:Lheb;

.field static final B:Lheb;

.field static final C:Lheg;

.field static final D:Lhee;

.field static final E:Lheg;

.field static final F:Lhee;

.field static final G:Lheg;

.field static final H:Lhee;

.field static final I:Lheb;

.field static final J:Lhee;

.field static final K:Lheg;

.field static final L:Lheb;

.field static final M:Lhee;

.field static final N:Lheg;

.field static final a:Lhee;

.field static final b:Lheb;

.field static final c:Lhed;

.field static final d:Lhed;

.field static final e:Lhed;

.field static final f:Lhed;

.field static final g:Lhed;

.field static final h:Lhed;

.field static final i:Lhed;

.field static final j:Lhed;

.field static final k:Lhed;

.field static final l:Lhed;

.field static final m:Lhed;

.field static final n:Lhed;

.field static final o:Lhed;

.field static final p:Lhed;

.field static final q:Lhed;

.field static final r:Lhed;

.field static final s:Lhed;

.field static final t:Lhed;

.field static final u:Lhed;

.field static final v:Lhed;

.field static final w:Lhed;

.field static final x:Lhee;

.field static final y:Lheb;

.field static final z:Lheb;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/16 v0, 0x2710

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lhee;

    .line 8
    .line 9
    const-string v2, "TextClassifierParams__clipboard_foreground_package_delay_ms"

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lgnt;->a:Lhee;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Lheb;

    .line 22
    .line 23
    const-string v3, "TextClassifierParams__suppress_aiai_textclassifiers"

    .line 24
    .line 25
    invoke-direct {v2, v3, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 26
    .line 27
    .line 28
    sput-object v2, Lgnt;->b:Lheb;

    .line 29
    .line 30
    const v2, 0x3ea3d70a    # 0.32f

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Lhed;

    .line 38
    .line 39
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_ADDRESS"

    .line 40
    .line 41
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 42
    .line 43
    .line 44
    sput-object v3, Lgnt;->c:Lhed;

    .line 45
    .line 46
    new-instance v3, Lhed;

    .line 47
    .line 48
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_EMAIL"

    .line 49
    .line 50
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 51
    .line 52
    .line 53
    sput-object v3, Lgnt;->d:Lhed;

    .line 54
    .line 55
    new-instance v3, Lhed;

    .line 56
    .line 57
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_PHONE_NUMBER"

    .line 58
    .line 59
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 60
    .line 61
    .line 62
    sput-object v3, Lgnt;->e:Lhed;

    .line 63
    .line 64
    new-instance v3, Lhed;

    .line 65
    .line 66
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_WEB_URL"

    .line 67
    .line 68
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 69
    .line 70
    .line 71
    sput-object v3, Lgnt;->f:Lhed;

    .line 72
    .line 73
    new-instance v3, Lhed;

    .line 74
    .line 75
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_DATE_TIME"

    .line 76
    .line 77
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 78
    .line 79
    .line 80
    sput-object v3, Lgnt;->g:Lhed;

    .line 81
    .line 82
    new-instance v3, Lhed;

    .line 83
    .line 84
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_DATE"

    .line 85
    .line 86
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 87
    .line 88
    .line 89
    sput-object v3, Lgnt;->h:Lhed;

    .line 90
    .line 91
    new-instance v3, Lhed;

    .line 92
    .line 93
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_selection_FLIGHT_NUMBER"

    .line 94
    .line 95
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 96
    .line 97
    .line 98
    sput-object v3, Lgnt;->i:Lhed;

    .line 99
    .line 100
    new-instance v3, Lhed;

    .line 101
    .line 102
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_ADDRESS"

    .line 103
    .line 104
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 105
    .line 106
    .line 107
    sput-object v3, Lgnt;->j:Lhed;

    .line 108
    .line 109
    new-instance v3, Lhed;

    .line 110
    .line 111
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_EMAIL"

    .line 112
    .line 113
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 114
    .line 115
    .line 116
    sput-object v3, Lgnt;->k:Lhed;

    .line 117
    .line 118
    new-instance v3, Lhed;

    .line 119
    .line 120
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_PHONE_NUMBER"

    .line 121
    .line 122
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 123
    .line 124
    .line 125
    sput-object v3, Lgnt;->l:Lhed;

    .line 126
    .line 127
    new-instance v3, Lhed;

    .line 128
    .line 129
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_WEB_URL"

    .line 130
    .line 131
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 132
    .line 133
    .line 134
    sput-object v3, Lgnt;->m:Lhed;

    .line 135
    .line 136
    new-instance v3, Lhed;

    .line 137
    .line 138
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_DATE_TIME"

    .line 139
    .line 140
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 141
    .line 142
    .line 143
    sput-object v3, Lgnt;->n:Lhed;

    .line 144
    .line 145
    new-instance v3, Lhed;

    .line 146
    .line 147
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_DATE"

    .line 148
    .line 149
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 150
    .line 151
    .line 152
    sput-object v3, Lgnt;->o:Lhed;

    .line 153
    .line 154
    new-instance v3, Lhed;

    .line 155
    .line 156
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_classification_FLIGHT_NUMBER"

    .line 157
    .line 158
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 159
    .line 160
    .line 161
    sput-object v3, Lgnt;->p:Lhed;

    .line 162
    .line 163
    new-instance v3, Lhed;

    .line 164
    .line 165
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_text_link_ADDRESS"

    .line 166
    .line 167
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 168
    .line 169
    .line 170
    sput-object v3, Lgnt;->q:Lhed;

    .line 171
    .line 172
    new-instance v3, Lhed;

    .line 173
    .line 174
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_text_link_EMAIL"

    .line 175
    .line 176
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 177
    .line 178
    .line 179
    sput-object v3, Lgnt;->r:Lhed;

    .line 180
    .line 181
    new-instance v3, Lhed;

    .line 182
    .line 183
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_text_link_PHONE_NUMBER"

    .line 184
    .line 185
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 186
    .line 187
    .line 188
    sput-object v3, Lgnt;->s:Lhed;

    .line 189
    .line 190
    new-instance v3, Lhed;

    .line 191
    .line 192
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_text_link_WEB_URL"

    .line 193
    .line 194
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 195
    .line 196
    .line 197
    sput-object v3, Lgnt;->t:Lhed;

    .line 198
    .line 199
    const/high16 v3, 0x40000000    # 2.0f

    .line 200
    .line 201
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    new-instance v4, Lhed;

    .line 206
    .line 207
    const-string v5, "TextClassifierParams__annotation_cutoff_vertical_text_link_DATE_TIME"

    .line 208
    .line 209
    invoke-direct {v4, v5, v3}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 210
    .line 211
    .line 212
    sput-object v4, Lgnt;->u:Lhed;

    .line 213
    .line 214
    new-instance v4, Lhed;

    .line 215
    .line 216
    const-string v5, "TextClassifierParams__annotation_cutoff_vertical_text_link_DATE"

    .line 217
    .line 218
    invoke-direct {v4, v5, v3}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 219
    .line 220
    .line 221
    sput-object v4, Lgnt;->v:Lhed;

    .line 222
    .line 223
    new-instance v3, Lhed;

    .line 224
    .line 225
    const-string v4, "TextClassifierParams__annotation_cutoff_vertical_text_link_FLIGHT_NUMBER"

    .line 226
    .line 227
    invoke-direct {v3, v4, v2}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 228
    .line 229
    .line 230
    sput-object v3, Lgnt;->w:Lhed;

    .line 231
    .line 232
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    new-instance v2, Lhee;

    .line 237
    .line 238
    const-string v3, "TextClassifierParams__max_allowable_bins_requests"

    .line 239
    .line 240
    invoke-direct {v2, v3, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 241
    .line 242
    .line 243
    sput-object v2, Lgnt;->x:Lhee;

    .line 244
    .line 245
    new-instance v0, Lheb;

    .line 246
    .line 247
    const-string v2, "TextClassifierParams__use_vocab_annotator"

    .line 248
    .line 249
    invoke-direct {v0, v2, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 250
    .line 251
    .line 252
    sput-object v0, Lgnt;->y:Lheb;

    .line 253
    .line 254
    const/4 v0, 0x1

    .line 255
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    new-instance v3, Lheb;

    .line 260
    .line 261
    const-string v4, "TextClassifierParams__enable_location_scorer"

    .line 262
    .line 263
    invoke-direct {v3, v4, v2}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 264
    .line 265
    .line 266
    sput-object v3, Lgnt;->z:Lheb;

    .line 267
    .line 268
    new-instance v3, Lheb;

    .line 269
    .line 270
    const-string v4, "TextClassifierParams__disable_smartreply_action_on_32bit_devices"

    .line 271
    .line 272
    invoke-direct {v3, v4, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 273
    .line 274
    .line 275
    sput-object v3, Lgnt;->A:Lheb;

    .line 276
    .line 277
    new-instance v3, Lheb;

    .line 278
    .line 279
    const-string v4, "TextClassifierTcLib__log_latency"

    .line 280
    .line 281
    invoke-direct {v3, v4, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 282
    .line 283
    .line 284
    sput-object v3, Lgnt;->B:Lheb;

    .line 285
    .line 286
    new-instance v3, Lheg;

    .line 287
    .line 288
    const-string v4, "TextClassifierTcLib__tclib_annotator_superpacks_manifest_url_template"

    .line 289
    .line 290
    const-string v5, "https://gstatic.com/matchmaker/tclib_models/annotator/v%{VERSION}/%{LOCALE}/superpacks_manifest.zip"

    .line 291
    .line 292
    invoke-direct {v3, v4, v5}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    sput-object v3, Lgnt;->C:Lheg;

    .line 296
    .line 297
    const/16 v3, 0x323

    .line 298
    .line 299
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    new-instance v4, Lhee;

    .line 304
    .line 305
    const-string v5, "TextClassifierTcLib__tclib_annotator_superpacks_manifest_version"

    .line 306
    .line 307
    invoke-direct {v4, v5, v3}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 308
    .line 309
    .line 310
    sput-object v4, Lgnt;->D:Lhee;

    .line 311
    .line 312
    new-instance v3, Lheg;

    .line 313
    .line 314
    const-string v4, "TextClassifierTcLib__tclib_actions_superpacks_manifest_url_template"

    .line 315
    .line 316
    const-string v5, "https://gstatic.com/matchmaker/tclib_models/actions/v%{VERSION}/%{LOCALE}/superpacks_manifest.zip"

    .line 317
    .line 318
    invoke-direct {v3, v4, v5}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    sput-object v3, Lgnt;->E:Lheg;

    .line 322
    .line 323
    const/16 v3, 0x68

    .line 324
    .line 325
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    new-instance v4, Lhee;

    .line 330
    .line 331
    const-string v5, "TextClassifierTcLib__tclib_actions_superpacks_manifest_version"

    .line 332
    .line 333
    invoke-direct {v4, v5, v3}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 334
    .line 335
    .line 336
    sput-object v4, Lgnt;->F:Lhee;

    .line 337
    .line 338
    new-instance v3, Lheg;

    .line 339
    .line 340
    const-string v4, "TextClassifierTcLib__tclib_langid_superpacks_manifest_url_template"

    .line 341
    .line 342
    const-string v5, "https://gstatic.com/matchmaker/tclib_models/langid/v%{VERSION}/superpacks_manifest.zip"

    .line 343
    .line 344
    invoke-direct {v3, v4, v5}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    sput-object v3, Lgnt;->G:Lheg;

    .line 348
    .line 349
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    new-instance v3, Lhee;

    .line 354
    .line 355
    const-string v4, "TextClassifierTcLib__tclib_langid_superpacks_manifest_version"

    .line 356
    .line 357
    invoke-direct {v3, v4, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 358
    .line 359
    .line 360
    sput-object v3, Lgnt;->H:Lhee;

    .line 361
    .line 362
    new-instance v0, Lheb;

    .line 363
    .line 364
    const-string v3, "TextClassifierTcLib__enable_superpacks_kg_actions_ranking"

    .line 365
    .line 366
    invoke-direct {v0, v3, v2}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 367
    .line 368
    .line 369
    sput-object v0, Lgnt;->I:Lheb;

    .line 370
    .line 371
    const v0, 0x3383d

    .line 372
    .line 373
    .line 374
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    new-instance v2, Lhee;

    .line 379
    .line 380
    const-string v3, "TextClassifierTcLib__kg_actions_ranking_superpacks_manifest_version"

    .line 381
    .line 382
    invoke-direct {v2, v3, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 383
    .line 384
    .line 385
    sput-object v2, Lgnt;->J:Lhee;

    .line 386
    .line 387
    new-instance v0, Lheg;

    .line 388
    .line 389
    const-string v2, "TextClassifierTcLib__kg_actions_ranking_superpacks_url_template"

    .line 390
    .line 391
    const-string v3, "https://gstatic.com/matchmaker/kg_actions_ranking_table/%{VERSION}/superpacks_manifest.zip"

    .line 392
    .line 393
    invoke-direct {v0, v2, v3}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    sput-object v0, Lgnt;->K:Lheg;

    .line 397
    .line 398
    new-instance v0, Lheb;

    .line 399
    .line 400
    const-string v2, "TextClassifierTcLib__enable_personalized_smart_reply"

    .line 401
    .line 402
    invoke-direct {v0, v2, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 403
    .line 404
    .line 405
    sput-object v0, Lgnt;->L:Lheb;

    .line 406
    .line 407
    const v0, 0x188f00c

    .line 408
    .line 409
    .line 410
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    new-instance v1, Lhee;

    .line 415
    .line 416
    const-string v2, "TextClassifierTcLib__sentence_piece_tokenizer_superpacks_manifest_version"

    .line 417
    .line 418
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 419
    .line 420
    .line 421
    sput-object v1, Lgnt;->M:Lhee;

    .line 422
    .line 423
    new-instance v0, Lheg;

    .line 424
    .line 425
    const-string v1, "TextClassifierTcLib__sentence_piece_tokenizer_superpacks_manifest_url_template"

    .line 426
    .line 427
    const-string v2, "https://www.gstatic.com/matchmaker/tclib_models/tokenizer/v%{VERSION}/superpacks_manifest.zip"

    .line 428
    .line 429
    invoke-direct {v0, v1, v2}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    sput-object v0, Lgnt;->N:Lheg;

    .line 433
    .line 434
    return-void
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
.end method
