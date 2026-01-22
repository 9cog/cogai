.class public final Lhcx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhcl;


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;

.field private static final c:J


# instance fields
.field private final d:Lhcq;

.field private final e:Lhcz;

.field private final f:Ljava/util/ArrayList;

.field private final g:Ljava/util/HashMap;

.field private final h:Ljava/util/HashMap;

.field private final i:Lhdi;

.field private final j:Lhdo;

.field private final k:Lj$/util/Optional;

.field private final l:Lhdy;

.field private m:Lhcn;

.field private n:Lhcp;

.field private o:J

.field private p:J

.field private q:J

.field private r:J

.field private s:I

.field private t:Lecm;

.field private u:Lggp;

.field private final v:Lfqf;

.field private final w:Lndp;

.field private x:Lpac;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lfmi;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lhcx;->b:Llph;

    .line 4
    .line 5
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    const-wide/16 v1, 0x1

    .line 8
    .line 9
    sget-object v3, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    sput-wide v0, Lhcx;->c:J

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(Lhcz;Lhcq;Lndp;Lhdi;Lj$/util/Optional;Lhdy;Lfqf;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lhcx;->f:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Lggp;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Lggp;-><init>([B)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lhcx;->u:Lggp;

    .line 18
    .line 19
    iput-object p1, p0, Lhcx;->e:Lhcz;

    .line 20
    .line 21
    iput-object p2, p0, Lhcx;->d:Lhcq;

    .line 22
    .line 23
    iput-object p3, p0, Lhcx;->w:Lndp;

    .line 24
    .line 25
    new-instance p1, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lhcx;->g:Ljava/util/HashMap;

    .line 31
    .line 32
    new-instance p1, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lhcx;->h:Ljava/util/HashMap;

    .line 38
    .line 39
    iput-object p4, p0, Lhcx;->i:Lhdi;

    .line 40
    .line 41
    const-string p1, ""

    .line 42
    .line 43
    invoke-virtual {p4, p1}, Lhdi;->a(Ljava/lang/String;)Lhdo;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    new-instance p3, Lhcn;

    .line 48
    .line 49
    invoke-direct {p3, p2}, Lhcn;-><init>(Lhdo;)V

    .line 50
    .line 51
    .line 52
    iput-object p3, p0, Lhcx;->m:Lhcn;

    .line 53
    .line 54
    iget-object p2, p0, Lhcx;->u:Lggp;

    .line 55
    .line 56
    const-string v0, "<ACTIVITY_EVENT>"

    .line 57
    .line 58
    invoke-virtual {p2, v0, p3}, Lggp;->h(Ljava/lang/String;Lhda;)V

    .line 59
    .line 60
    .line 61
    sget p2, Llgq;->d:I

    .line 62
    .line 63
    sget-object p2, Llmc;->a:Llgq;

    .line 64
    .line 65
    new-instance p3, Lhcp;

    .line 66
    .line 67
    invoke-direct {p3, p2}, Lhcp;-><init>(Llgq;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, Lhcp;->b()V

    .line 71
    .line 72
    .line 73
    sget-object p2, Lhcq;->a:Llph;

    .line 74
    .line 75
    invoke-virtual {p2}, Llpf;->m()Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v0, "createEmptyAnnotatorProcessor"

    .line 80
    .line 81
    const/16 v1, 0x3a

    .line 82
    .line 83
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/AnnotatorProcessorFactory"

    .line 84
    .line 85
    const-string v3, "AnnotatorProcessorFactory.java"

    .line 86
    .line 87
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, Llpe;

    .line 92
    .line 93
    const-string v0, "creating empty annotator graph"

    .line 94
    .line 95
    invoke-interface {p2, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iput-object p3, p0, Lhcx;->n:Lhcp;

    .line 99
    .line 100
    iget-object p2, p4, Lhdi;->a:Lj$/util/Optional;

    .line 101
    .line 102
    invoke-virtual {p2}, Lj$/util/Optional;->isPresent()Z

    .line 103
    .line 104
    .line 105
    iget-object p2, p4, Lhdi;->a:Lj$/util/Optional;

    .line 106
    .line 107
    invoke-virtual {p2}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-interface {p2}, Leda;->f()Lhmg;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object p3, p4, Lhdi;->c:Lnzn;

    .line 116
    .line 117
    iget-object p4, p4, Lhdi;->b:Ljava/util/concurrent/Executor;

    .line 118
    .line 119
    new-instance v0, Lhdo;

    .line 120
    .line 121
    invoke-direct {v0, p2, p1, p3, p4}, Lhdo;-><init>(Lhmg;Ljava/lang/String;Lnzn;Ljava/util/concurrent/Executor;)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, Lhcx;->j:Lhdo;

    .line 125
    .line 126
    iput-object p5, p0, Lhcx;->k:Lj$/util/Optional;

    .line 127
    .line 128
    iput-object p6, p0, Lhcx;->l:Lhdy;

    .line 129
    .line 130
    iput-object p7, p0, Lhcx;->v:Lfqf;

    .line 131
    .line 132
    sget-object p1, Lecm;->a:Lecm;

    .line 133
    .line 134
    iput-object p1, p0, Lhcx;->t:Lecm;

    .line 135
    .line 136
    return-void
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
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
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
.end method

.method private final declared-synchronized j(Lbqu;Ljava/lang/String;)Lbqu;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 3
    .line 4
    invoke-virtual {v0, p2}, Lggp;->f(Ljava/lang/String;)Lhda;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-object p1

    .line 12
    :cond_0
    :try_start_1
    invoke-interface {v0}, Lhda;->d()Lbqu;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    iget-object v2, v1, Lbqu;->b:Landroid/content/ComponentName;

    .line 17
    .line 18
    invoke-static {v2}, Lhcx;->r(Landroid/content/ComponentName;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-interface {v0}, Lhda;->j()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    sget-object v0, Lhcx;->b:Llph;

    .line 31
    .line 32
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Llpe;

    .line 37
    .line 38
    const-string v1, "PipelineImpl.java"

    .line 39
    .line 40
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 41
    .line 42
    const-string v3, "findTaskKey"

    .line 43
    .line 44
    const/16 v4, 0x228

    .line 45
    .line 46
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v1, "Could not find valid task key and component name in any parent of session %s, using original task key"

    .line 53
    .line 54
    invoke-interface {v0, v1, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    .line 57
    monitor-exit p0

    .line 58
    return-object p1

    .line 59
    :cond_1
    :try_start_2
    iget-object v1, p0, Lhcx;->u:Lggp;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Lggp;->f(Ljava/lang/String;)Lhda;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    sget-object v0, Lhcx;->b:Llph;

    .line 68
    .line 69
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "PipelineImpl.java"

    .line 74
    .line 75
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 76
    .line 77
    const-string v3, "findTaskKey"

    .line 78
    .line 79
    const/16 v4, 0x231

    .line 80
    .line 81
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Llpe;

    .line 86
    .line 87
    const-string v1, "Parent session %s is orphaned, using original task key"

    .line 88
    .line 89
    invoke-interface {v0, v1, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    .line 91
    .line 92
    monitor-exit p0

    .line 93
    return-object p1

    .line 94
    :cond_2
    :try_start_3
    invoke-interface {v0}, Lhda;->d()Lbqu;

    .line 95
    .line 96
    .line 97
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    monitor-exit p0

    .line 100
    return-object v1

    .line 101
    :catchall_0
    move-exception p1

    .line 102
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 103
    throw p1
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method

.method private final declared-synchronized k(Ljava/lang/String;)Lhda;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lggp;->f(Ljava/lang/String;)Lhda;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw p1
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method private final declared-synchronized l(Landroid/content/ComponentName;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, Lhcx;->r(Landroid/content/ComponentName;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 9
    .line 10
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/16 v1, 0x63

    .line 19
    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 24
    .line 25
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lhct;

    .line 34
    .line 35
    invoke-direct {v1, p1}, Lhct;-><init>(Landroid/content/ComponentName;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget v1, Llgq;->d:I

    .line 43
    .line 44
    sget-object v1, Lled;->a:Lj$/util/stream/Collector;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    add-int/lit8 v1, v1, -0x63

    .line 57
    .line 58
    if-lez v1, :cond_1

    .line 59
    .line 60
    sget-object v2, Lhcx;->b:Llph;

    .line 61
    .line 62
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Llpe;

    .line 67
    .line 68
    const-string v3, "PipelineImpl.java"

    .line 69
    .line 70
    const-string v4, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 71
    .line 72
    const-string v5, "cleanupChildSessionsOverLimit"

    .line 73
    .line 74
    const/16 v6, 0x293

    .line 75
    .line 76
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Llpe;

    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    const-string v4, "Removing %d tasks from the pipeline to avoid exceeding the maximum number of %d child sessions for component %s"

    .line 87
    .line 88
    const/16 v5, 0x64

    .line 89
    .line 90
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-interface {v2, v4, v3, v5, p1}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance v0, Lhcu;

    .line 102
    .line 103
    invoke-direct {v0}, Lhcu;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->sorted(Ljava/util/Comparator;)Lj$/util/stream/Stream;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    int-to-long v0, v1

    .line 111
    invoke-interface {p1, v0, v1}, Lj$/util/stream/Stream;->limit(J)Lj$/util/stream/Stream;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance v0, Lhcv;

    .line 116
    .line 117
    invoke-direct {v0}, Lhcv;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    new-instance v0, Lhcw;

    .line 125
    .line 126
    invoke-direct {v0, p0}, Lhcw;-><init>(Lhcx;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->forEach(Ljava/util/function/Consumer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 130
    .line 131
    .line 132
    monitor-exit p0

    .line 133
    return-void

    .line 134
    :cond_1
    :goto_0
    monitor-exit p0

    .line 135
    return-void

    .line 136
    :catchall_0
    move-exception p1

    .line 137
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    throw p1
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method private final declared-synchronized m(Lhda;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lhcx;->n()V

    .line 3
    .line 4
    .line 5
    invoke-interface {p1}, Lhda;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1}, Lhda;->o()Lhdo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {p1}, Lhda;->j()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Lhdo;->e()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lhcx;->j:Lhdo;

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lhdo;->b(Lhdo;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Lhdo;->c()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v1, p0, Lhcx;->g:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-interface {p1}, Lhda;->d()Lbqu;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v2, v2, Lbqu;->b:Landroid/content/ComponentName;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/util/Map;

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    iget-object v1, p0, Lhcx;->h:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-interface {p1}, Lhda;->d()Lbqu;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p1, p1, Lbqu;->b:Landroid/content/ComponentName;

    .line 60
    .line 61
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/util/HashMap;

    .line 66
    .line 67
    if-eqz p1, :cond_2

    .line 68
    .line 69
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :cond_2
    :goto_0
    monitor-exit p0

    .line 83
    return-void

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    throw p1
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method private final n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lhcx;->k:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lhcx;->k:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Lehc;->n:Lehc;

    .line 13
    .line 14
    invoke-interface {p0, v0}, Lehd;->b(Lehc;)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
.end method

.method private final declared-synchronized o(Z)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->j:Lhdo;

    .line 3
    .line 4
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 5
    .line 6
    iget-wide v2, v0, Lhdo;->l:J

    .line 7
    .line 8
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    invoke-virtual {v1, v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    iget-object v0, v0, Lhdo;->c:Leil;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Leil;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    add-long/2addr v2, v0

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    sget-wide v0, Lhcx;->c:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    cmp-long p1, v2, v0

    .line 26
    .line 27
    if-ltz p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :cond_1
    :goto_0
    :try_start_1
    iget-object p1, p0, Lhcx;->m:Lhcn;

    .line 33
    .line 34
    iget-object p1, p1, Lhcn;->a:Lhdo;

    .line 35
    .line 36
    iget-object v0, p0, Lhcx;->j:Lhdo;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Lhdo;->b(Lhdo;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lhdo;->e()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lhdo;->c()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lhcx;->j:Lhdo;

    .line 48
    .line 49
    invoke-virtual {p1}, Lhdo;->e()V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lhcx;->j:Lhdo;

    .line 53
    .line 54
    invoke-virtual {p1}, Lhdo;->c()V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lhcx;->j:Lhdo;

    .line 58
    .line 59
    invoke-virtual {p1}, Lhdo;->d()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return-void

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    throw p1
    .line 67
    .line 68
    .line 69
.end method

.method private final p()V
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->f:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 13
    .line 14
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lhda;

    .line 33
    .line 34
    instance-of v2, v1, Lhdh;

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    check-cast v1, Lhdh;

    .line 39
    .line 40
    iget-boolean v1, v1, Lhdh;->h:Z

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 47
    .line 48
    iget-object v1, p0, Lhcx;->f:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lhcx;->f:Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 56
    .line 57
    .line 58
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 59
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const/4 v2, 0x0

    .line 64
    move v3, v2

    .line 65
    :goto_0
    if-ge v3, v1, :cond_3

    .line 66
    .line 67
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Lbqs;

    .line 72
    .line 73
    invoke-interface {v4}, Lbqs;->b()V

    .line 74
    .line 75
    .line 76
    add-int/lit8 v3, v3, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    monitor-enter p0

    .line 80
    :try_start_1
    iget-object v1, p0, Lhcx;->n:Lhcp;

    .line 81
    .line 82
    iget-object v3, p0, Lhcx;->d:Lhcq;

    .line 83
    .line 84
    invoke-virtual {v3}, Lhcq;->a()Lhcp;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    iput-object v3, p0, Lhcx;->n:Lhcp;

    .line 89
    .line 90
    iget-object v3, v3, Lhcp;->c:Lecm;

    .line 91
    .line 92
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    invoke-direct {p0, v3}, Lhcx;->q(Lecm;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    :goto_1
    if-ge v2, p0, :cond_4

    .line 101
    .line 102
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Lbqs;

    .line 107
    .line 108
    invoke-interface {v3}, Lbqs;->a()V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v2, v2, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    :try_start_2
    invoke-virtual {v1}, Lhcp;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :catch_0
    move-exception v9

    .line 119
    sget-object p0, Lhcx;->b:Llph;

    .line 120
    .line 121
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const-string v4, "Failed to release current AnnotatorProcessor"

    .line 126
    .line 127
    const-string v8, "PipelineImpl.java"

    .line 128
    .line 129
    const-string v5, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 130
    .line 131
    const-string v6, "tryUpdate"

    .line 132
    .line 133
    const/16 v7, 0x2f4

    .line 134
    .line 135
    invoke-static/range {v3 .. v9}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :catchall_0
    move-exception v0

    .line 140
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 141
    throw v0

    .line 142
    :catchall_1
    move-exception v0

    .line 143
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 144
    throw v0
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method private final q(Lecm;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lhcx;->x:Lpac;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lhcx;->t:Lecm;

    .line 7
    .line 8
    sget-object p1, Lecm;->a:Lecm;

    .line 9
    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lhcx;->t:Lecm;

    .line 21
    .line 22
    invoke-static {v1, p1}, Ldoz;->g(Lecm;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lhcx;->l:Lhdy;

    .line 26
    .line 27
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lhba;

    .line 32
    .line 33
    iget-boolean v1, v1, Lhba;->b:Z

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    iget-object v1, p0, Lhcx;->v:Lfqf;

    .line 38
    .line 39
    invoke-virtual {v1}, Lfqf;->d()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    sget-object v1, Llmi;->a:Llmi;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v1, v1, Lfqf;->a:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {v1}, Llab;->a()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Llhz;

    .line 55
    .line 56
    :goto_0
    invoke-static {v1}, Lecm;->a(Ljava/util/Collection;)Lecm;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1, p1}, Ldoz;->g(Lecm;Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v1, p0, Lhcx;->l:Lhdy;

    .line 64
    .line 65
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lhba;

    .line 70
    .line 71
    iget-object v1, v1, Lhba;->c:Llgq;

    .line 72
    .line 73
    invoke-virtual {v1}, Llgq;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_5

    .line 78
    .line 79
    iget-object v1, p0, Lhcx;->l:Lhdy;

    .line 80
    .line 81
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lhba;

    .line 86
    .line 87
    iget-object v1, v1, Lhba;->c:Llgq;

    .line 88
    .line 89
    invoke-virtual {v1}, Llgq;->size()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    const/4 v3, 0x1

    .line 94
    if-ne v2, v3, :cond_4

    .line 95
    .line 96
    const-string v2, "*"

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Llgq;->contains(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_3

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    sget-object p1, Lecm;->a:Lecm;

    .line 106
    .line 107
    iput-object p1, p0, Lhcx;->t:Lecm;

    .line 108
    .line 109
    iget-object p1, p0, Lhcx;->x:Lpac;

    .line 110
    .line 111
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lhcx;->t:Lecm;

    .line 115
    .line 116
    iget-object v0, p0, Lecm;->b:Llhz;

    .line 117
    .line 118
    iget-object p0, p0, Lecm;->c:Llhz;

    .line 119
    .line 120
    invoke-virtual {p1, v0, p0}, Lpac;->B(Ljava/util/Set;Ljava/util/Set;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_4
    :goto_1
    invoke-static {v1}, Lecm;->a(Ljava/util/Collection;)Lecm;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_5
    invoke-static {p1, v0}, Ldoz;->f(Ljava/util/List;Ljava/util/List;)Lecm;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, Lhcx;->t:Lecm;

    .line 136
    .line 137
    iget-object p1, p0, Lhcx;->x:Lpac;

    .line 138
    .line 139
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object p0, p0, Lhcx;->t:Lecm;

    .line 143
    .line 144
    iget-object v0, p0, Lecm;->b:Llhz;

    .line 145
    .line 146
    iget-object p0, p0, Lecm;->c:Llhz;

    .line 147
    .line 148
    invoke-virtual {p1, v0, p0}, Lpac;->B(Ljava/util/Set;Ljava/util/Set;)V

    .line 149
    .line 150
    .line 151
    return-void
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method private static r(Landroid/content/ComponentName;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-static {v1}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lhgz;->ay(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return v2

    .line 27
    :cond_1
    move v0, v2

    .line 28
    :cond_2
    :goto_0
    return v0
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final declared-synchronized s(Lbqu;Ljava/lang/String;Ljava/lang/String;Lbqp;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lhcx;->n()V

    .line 3
    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lhcx;->b:Llph;

    .line 8
    .line 9
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Llpe;

    .line 14
    .line 15
    const-string p3, "PipelineImpl.java"

    .line 16
    .line 17
    const-string p4, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 18
    .line 19
    const-string v0, "createTask"

    .line 20
    .line 21
    const/16 v1, 0x1e4

    .line 22
    .line 23
    invoke-interface {p1, p4, v0, v1, p3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llpe;

    .line 28
    .line 29
    const-string p3, "Cannot create task without key for %s"

    .line 30
    .line 31
    invoke-interface {p1, p3, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    if-eqz p3, :cond_2

    .line 38
    .line 39
    :try_start_1
    invoke-direct {p0, p1, p3}, Lhcx;->j(Lbqu;Ljava/lang/String;)Lbqu;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object v1, p0, Lhcx;->u:Lggp;

    .line 44
    .line 45
    invoke-virtual {v1, p3}, Lggp;->f(Ljava/lang/String;)Lhda;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    instance-of v1, p3, Lhdh;

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    move-object v0, p3

    .line 54
    check-cast v0, Lhdh;

    .line 55
    .line 56
    iget-object v0, v0, Lhdh;->e:Lhdo;

    .line 57
    .line 58
    :cond_1
    move-object v5, p3

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move-object v5, v0

    .line 61
    :goto_0
    if-nez v0, :cond_3

    .line 62
    .line 63
    iget-object p3, p0, Lhcx;->i:Lhdi;

    .line 64
    .line 65
    iget-object v0, p1, Lbqu;->b:Landroid/content/ComponentName;

    .line 66
    .line 67
    invoke-virtual {v0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p3, v0}, Lhdi;->a(Ljava/lang/String;)Lhdo;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    invoke-virtual {p3}, Lhdo;->d()V

    .line 76
    .line 77
    .line 78
    move-object v4, p3

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object v4, v0

    .line 81
    :goto_1
    iget-object p3, p0, Lhcx;->l:Lhdy;

    .line 82
    .line 83
    invoke-interface {p3}, Lhdy;->f()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    check-cast p3, Lhba;

    .line 88
    .line 89
    iget-boolean p3, p3, Lhba;->g:Z

    .line 90
    .line 91
    if-eqz p3, :cond_5

    .line 92
    .line 93
    sget-object p3, Lhdh;->a:Lbqp;

    .line 94
    .line 95
    new-instance v2, Lhdf;

    .line 96
    .line 97
    invoke-direct {v2}, Lhdf;-><init>()V

    .line 98
    .line 99
    .line 100
    if-nez p4, :cond_4

    .line 101
    .line 102
    sget-object p4, Lhdh;->a:Lbqp;

    .line 103
    .line 104
    :cond_4
    move-object v3, p4

    .line 105
    move-object v0, p1

    .line 106
    move-object v1, p2

    .line 107
    invoke-static/range {v0 .. v5}, Lhdh;->t(Lbqu;Ljava/lang/String;Lbra;Lbqp;Lhdo;Lhda;)Lhdh;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    invoke-static {p1, p2, p4, v4, v5}, Lhdh;->r(Lbqu;Ljava/lang/String;Lbqp;Lhdo;Lhda;)Lhdh;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    :goto_2
    iget-object p4, p3, Lhdh;->b:Lbqu;

    .line 117
    .line 118
    iget-object p4, p4, Lbqu;->b:Landroid/content/ComponentName;

    .line 119
    .line 120
    invoke-direct {p0, p4}, Lhcx;->l(Landroid/content/ComponentName;)V

    .line 121
    .line 122
    .line 123
    iget-object p4, p0, Lhcx;->u:Lggp;

    .line 124
    .line 125
    invoke-virtual {p4, p2, p3}, Lggp;->h(Ljava/lang/String;Lhda;)V

    .line 126
    .line 127
    .line 128
    sget-object p3, Lhcx;->b:Llph;

    .line 129
    .line 130
    invoke-virtual {p3}, Llpf;->m()Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    const-string p4, "PipelineImpl.java"

    .line 135
    .line 136
    const-string v0, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 137
    .line 138
    const-string v1, "createTask"

    .line 139
    .line 140
    const/16 v2, 0x207

    .line 141
    .line 142
    invoke-interface {p3, v0, v1, v2, p4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    check-cast p3, Llpe;

    .line 147
    .line 148
    const-string p4, "TaskState.CREATED for %s/%s"

    .line 149
    .line 150
    invoke-interface {p3, p4, p1, p2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object p3, p0, Lhcx;->g:Ljava/util/HashMap;

    .line 154
    .line 155
    iget-object p4, p1, Lbqu;->b:Landroid/content/ComponentName;

    .line 156
    .line 157
    invoke-virtual {p3, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    check-cast p3, Ljava/util/HashMap;

    .line 162
    .line 163
    if-nez p3, :cond_6

    .line 164
    .line 165
    new-instance p3, Ljava/util/HashMap;

    .line 166
    .line 167
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 168
    .line 169
    .line 170
    iget-object p4, p0, Lhcx;->g:Ljava/util/HashMap;

    .line 171
    .line 172
    iget-object p1, p1, Lbqu;->b:Landroid/content/ComponentName;

    .line 173
    .line 174
    invoke-virtual {p4, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 178
    .line 179
    .line 180
    move-result-wide v0

    .line 181
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p3, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 186
    .line 187
    .line 188
    monitor-exit p0

    .line 189
    return-void

    .line 190
    :catchall_0
    move-exception p1

    .line 191
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    throw p1
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method private final declared-synchronized t(Ljava/lang/String;Lhda;Lbqy;Ldyt;Ldyw;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->e:Lhcz;

    .line 3
    .line 4
    invoke-virtual {v0, p2, p1}, Lhcz;->i(Lhda;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p3, Lbqy;->a:Llgq;

    .line 9
    .line 10
    invoke-virtual {v1}, Llgq;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v0, v2, :cond_3

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Llgq;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lbqx;

    .line 21
    .line 22
    iget-object v2, p0, Lhcx;->e:Lhcz;

    .line 23
    .line 24
    iget-object v3, v2, Lhcz;->d:Lbqx;

    .line 25
    .line 26
    if-ne v3, v1, :cond_0

    .line 27
    .line 28
    iget-object v3, v2, Lhcz;->c:Lhda;

    .line 29
    .line 30
    if-ne v3, p2, :cond_0

    .line 31
    .line 32
    iget-object v3, v2, Lhcz;->e:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    :cond_0
    iput-object v1, v2, Lhcz;->d:Lbqx;

    .line 41
    .line 42
    invoke-virtual {v2, p2, p1}, Lhcz;->i(Lhda;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v2, Lhcz;->b:Lhcy;

    .line 46
    .line 47
    invoke-virtual {v2}, Ldyy;->b()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v2, v1, Lbqx;->a:Lbqw;

    .line 51
    .line 52
    sget-object v3, Lbqw;->p:Lbqw;

    .line 53
    .line 54
    if-ne v2, v3, :cond_2

    .line 55
    .line 56
    iget-wide v2, p3, Lbqy;->d:J

    .line 57
    .line 58
    const-string v4, "onContentCaptureEvent ViewTreeAppeared"

    .line 59
    .line 60
    long-to-int v2, v2

    .line 61
    invoke-static {v4, v2}, Landroid/os/Trace;->endAsyncSection(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    const-string v2, "processViewTreeAppeared"

    .line 65
    .line 66
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lhcx;->n:Lhcp;

    .line 70
    .line 71
    iget-object v3, p0, Lhcx;->e:Lhcz;

    .line 72
    .line 73
    invoke-virtual {v2, v3, v1, p4, p5}, Lhcp;->a(Lhcz;Lbqx;Ldyt;Ldyw;)V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    iget-object v2, p0, Lhcx;->n:Lhcp;

    .line 81
    .line 82
    iget-object v3, p0, Lhcx;->e:Lhcz;

    .line 83
    .line 84
    invoke-virtual {v2, v3, v1, p4, p5}, Lhcp;->a(Lhcz;Lbqx;Ldyt;Ldyw;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    iget-object v1, p0, Lhcx;->e:Lhcz;

    .line 88
    .line 89
    iget-object v1, v1, Lhcz;->b:Lhcy;

    .line 90
    .line 91
    invoke-virtual {v1}, Ldyy;->b()V

    .line 92
    .line 93
    .line 94
    add-int/lit8 v0, v0, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    iget-object p1, p0, Lhcx;->e:Lhcz;

    .line 98
    .line 99
    const/4 p2, 0x0

    .line 100
    invoke-virtual {p1, p2, p2}, Lhcz;->i(Lhda;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    .line 103
    monitor-exit p0

    .line 104
    return-void

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    throw p1
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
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
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->e:Lhcz;

    .line 3
    .line 4
    iget-object v1, v0, Lhcz;->a:Ldyy;

    .line 5
    .line 6
    invoke-virtual {v1}, Ldyy;->b()V

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, Lhcz;->b:Lhcy;

    .line 10
    .line 11
    invoke-virtual {v1}, Ldyy;->b()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, v0, Lhcz;->c:Lhda;

    .line 16
    .line 17
    iput-object v1, v0, Lhcz;->d:Lbqx;

    .line 18
    .line 19
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 20
    .line 21
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lhda;

    .line 40
    .line 41
    invoke-direct {p0, v2}, Lhcx;->m(Lhda;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object v0, p0, Lhcx;->j:Lhdo;

    .line 46
    .line 47
    iget-object v2, p0, Lhcx;->m:Lhcn;

    .line 48
    .line 49
    iget-object v2, v2, Lhcn;->a:Lhdo;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lhdo;->b(Lhdo;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-direct {p0, v0}, Lhcx;->o(Z)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lhcx;->i:Lhdi;

    .line 59
    .line 60
    const-string v2, ""

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Lhdi;->a(Ljava/lang/String;)Lhdo;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v2, Lhcn;

    .line 67
    .line 68
    invoke-direct {v2, v0}, Lhcn;-><init>(Lhdo;)V

    .line 69
    .line 70
    .line 71
    iput-object v2, p0, Lhcx;->m:Lhcn;

    .line 72
    .line 73
    new-instance v0, Lggp;

    .line 74
    .line 75
    invoke-direct {v0, v1}, Lggp;-><init>([B)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lhcx;->u:Lggp;

    .line 79
    .line 80
    iget-object v1, p0, Lhcx;->m:Lhcn;

    .line 81
    .line 82
    const-string v2, "<ACTIVITY_EVENT>"

    .line 83
    .line 84
    invoke-virtual {v0, v2, v1}, Lggp;->h(Ljava/lang/String;Lhda;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    monitor-exit p0

    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    throw v0
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method

.method public final declared-synchronized b(Ljava/lang/String;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 3
    .line 4
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lhda;

    .line 23
    .line 24
    instance-of v2, v1, Lhdh;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v1}, Lhda;->d()Lbqu;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-object v2, v2, Lbqu;->b:Landroid/content/ComponentName;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    sget-object v2, Lhcx;->b:Llph;

    .line 45
    .line 46
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v3, "PipelineImpl.java"

    .line 51
    .line 52
    const-string v4, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 53
    .line 54
    const-string v5, "clearByPackage"

    .line 55
    .line 56
    const/16 v6, 0x127

    .line 57
    .line 58
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Llpe;

    .line 63
    .line 64
    invoke-interface {v1}, Lhda;->d()Lbqu;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const-string v4, "clear annotations for visual task, taskKey=%s"

    .line 69
    .line 70
    invoke-interface {v2, v4, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1}, Lhda;->n()Ldyy;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1}, Ldyy;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    monitor-exit p0

    .line 82
    return-void

    .line 83
    :catchall_0
    move-exception p1

    .line 84
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final declared-synchronized c(Lbqy;)V
    .locals 18

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    invoke-static {}, Lhdo;->f()V

    .line 7
    .line 8
    .line 9
    iget-object v8, v0, Lbqy;->a:Llgq;

    .line 10
    .line 11
    invoke-virtual {v8}, Llgq;->size()I

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    iget-object v11, v0, Lbqy;->b:Ljava/lang/String;

    .line 17
    .line 18
    if-ge v1, v9, :cond_1

    .line 19
    .line 20
    invoke-virtual {v8, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lbqx;

    .line 25
    .line 26
    iget-object v3, v2, Lbqx;->a:Lbqw;

    .line 27
    .line 28
    sget-object v4, Lbqw;->h:Lbqw;

    .line 29
    .line 30
    if-ne v3, v4, :cond_0

    .line 31
    .line 32
    iget-object v3, v0, Lbqy;->c:Lbqu;

    .line 33
    .line 34
    iget-object v4, v2, Lbqx;->d:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v2, v2, Lbqx;->c:Lbqp;

    .line 37
    .line 38
    invoke-direct {v7, v3, v11, v4, v2}, Lhcx;->s(Lbqu;Ljava/lang/String;Ljava/lang/String;Lbqp;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-direct {v7, v11}, Lhcx;->k(Ljava/lang/String;)Lhda;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    iget-object v1, v7, Lhcx;->m:Lhcn;

    .line 49
    .line 50
    iget-object v2, v0, Lbqy;->c:Lbqu;

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Lhcn;->r(Lbqu;)V

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    if-eqz v12, :cond_4

    .line 57
    .line 58
    iget-wide v2, v0, Lbqy;->d:J

    .line 59
    .line 60
    invoke-interface {v12, v2, v3}, Lhda;->q(J)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lhdo;

    .line 68
    .line 69
    iget-object v2, v2, Lhdo;->e:Leil;

    .line 70
    .line 71
    invoke-interface {v2}, Leil;->e()V

    .line 72
    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    :goto_1
    if-ge v2, v9, :cond_4

    .line 76
    .line 77
    invoke-virtual {v8, v2}, Llgq;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lbqx;

    .line 82
    .line 83
    iget-object v3, v3, Lbqx;->a:Lbqw;

    .line 84
    .line 85
    sget-object v4, Lbqw;->l:Lbqw;

    .line 86
    .line 87
    if-eq v3, v4, :cond_3

    .line 88
    .line 89
    sget-object v4, Lbqw;->m:Lbqw;

    .line 90
    .line 91
    if-eq v3, v4, :cond_3

    .line 92
    .line 93
    sget-object v4, Lbqw;->n:Lbqw;

    .line 94
    .line 95
    if-eq v3, v4, :cond_3

    .line 96
    .line 97
    sget-object v4, Lbqw;->o:Lbqw;

    .line 98
    .line 99
    if-eq v3, v4, :cond_3

    .line 100
    .line 101
    sget-object v4, Lbqw;->p:Lbqw;

    .line 102
    .line 103
    if-ne v3, v4, :cond_2

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_2
    invoke-static {v3}, Lbqx;->b(Lbqw;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_3

    .line 111
    .line 112
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    move-object v4, v3

    .line 117
    check-cast v4, Lhdo;

    .line 118
    .line 119
    iget v4, v4, Lhdo;->n:I

    .line 120
    .line 121
    add-int/2addr v4, v1

    .line 122
    check-cast v3, Lhdo;

    .line 123
    .line 124
    iput v4, v3, Lhdo;->n:I

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_3
    :goto_2
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    move-object v4, v3

    .line 132
    check-cast v4, Lhdo;

    .line 133
    .line 134
    iget v4, v4, Lhdo;->m:I

    .line 135
    .line 136
    add-int/2addr v4, v1

    .line 137
    check-cast v3, Lhdo;

    .line 138
    .line 139
    iput v4, v3, Lhdo;->m:I

    .line 140
    .line 141
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    iget v2, v7, Lhcx;->s:I

    .line 145
    .line 146
    add-int/2addr v2, v1

    .line 147
    iput v2, v7, Lhcx;->s:I

    .line 148
    .line 149
    instance-of v2, v12, Lhdh;

    .line 150
    .line 151
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 152
    .line 153
    .line 154
    move-result-wide v13

    .line 155
    if-eqz v2, :cond_15

    .line 156
    .line 157
    move-object v2, v12

    .line 158
    check-cast v2, Lhdh;

    .line 159
    .line 160
    iget-object v3, v0, Lbqy;->a:Llgq;

    .line 161
    .line 162
    const/4 v4, 0x0

    .line 163
    :goto_4
    invoke-virtual {v3}, Llgq;->size()I

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-ge v4, v5, :cond_14

    .line 168
    .line 169
    invoke-virtual {v3, v4}, Llgq;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    check-cast v5, Lbqx;

    .line 174
    .line 175
    iget-object v6, v5, Lbqx;->a:Lbqw;

    .line 176
    .line 177
    sget-object v15, Lbqw;->q:Lbqw;

    .line 178
    .line 179
    if-ne v6, v15, :cond_a

    .line 180
    .line 181
    iget-object v5, v5, Lbqx;->c:Lbqp;

    .line 182
    .line 183
    if-eqz v5, :cond_13

    .line 184
    .line 185
    iget-object v6, v2, Lhdh;->f:Lbqp;

    .line 186
    .line 187
    new-instance v15, Lbqo;

    .line 188
    .line 189
    invoke-direct {v15, v6}, Lbqo;-><init>(Lbqp;)V

    .line 190
    .line 191
    .line 192
    iget-object v10, v5, Lbqp;->a:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v10, :cond_5

    .line 195
    .line 196
    iput-object v10, v15, Lbqo;->a:Ljava/lang/String;

    .line 197
    .line 198
    :cond_5
    iget-object v10, v5, Lbqp;->c:Landroid/os/Bundle;

    .line 199
    .line 200
    if-eqz v10, :cond_6

    .line 201
    .line 202
    iput-object v10, v15, Lbqo;->b:Landroid/os/Bundle;

    .line 203
    .line 204
    :cond_6
    iget-object v10, v5, Lbqp;->e:Landroid/os/IBinder;

    .line 205
    .line 206
    if-eqz v10, :cond_7

    .line 207
    .line 208
    iput-object v10, v15, Lbqo;->c:Landroid/os/IBinder;

    .line 209
    .line 210
    :cond_7
    iget-object v6, v6, Lbqp;->b:Lbqh;

    .line 211
    .line 212
    iget-object v5, v5, Lbqp;->b:Lbqh;

    .line 213
    .line 214
    if-nez v5, :cond_8

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_8
    invoke-virtual {v5}, Lbqh;->a()Z

    .line 218
    .line 219
    .line 220
    move-result v10

    .line 221
    if-nez v10, :cond_9

    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_9
    move-object v6, v5

    .line 225
    :goto_5
    invoke-virtual {v15, v6}, Lbqo;->c(Lbqh;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v15}, Lbqo;->a()Lbqp;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    iput-object v5, v2, Lhdh;->f:Lbqp;

    .line 233
    .line 234
    goto/16 :goto_6

    .line 235
    .line 236
    :cond_a
    sget-object v10, Lbqw;->j:Lbqw;

    .line 237
    .line 238
    if-ne v6, v10, :cond_c

    .line 239
    .line 240
    invoke-virtual {v2}, Lhdh;->j()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    if-nez v5, :cond_b

    .line 245
    .line 246
    iget-object v5, v2, Lhdh;->e:Lhdo;

    .line 247
    .line 248
    iget-object v6, v5, Lhdo;->g:Leil;

    .line 249
    .line 250
    invoke-interface {v6}, Leil;->e()V

    .line 251
    .line 252
    .line 253
    iget-object v5, v5, Lhdo;->d:Leil;

    .line 254
    .line 255
    invoke-interface {v5}, Leil;->e()V

    .line 256
    .line 257
    .line 258
    :cond_b
    iput-boolean v1, v2, Lhdh;->h:Z

    .line 259
    .line 260
    invoke-virtual {v2}, Lhdh;->u()V

    .line 261
    .line 262
    .line 263
    goto/16 :goto_6

    .line 264
    .line 265
    :cond_c
    sget-object v10, Lbqw;->k:Lbqw;

    .line 266
    .line 267
    if-ne v6, v10, :cond_e

    .line 268
    .line 269
    invoke-virtual {v2}, Lhdh;->j()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    if-nez v5, :cond_d

    .line 274
    .line 275
    iget-object v5, v2, Lhdh;->e:Lhdo;

    .line 276
    .line 277
    iget-object v6, v5, Lhdo;->d:Leil;

    .line 278
    .line 279
    invoke-interface {v6}, Leil;->f()V

    .line 280
    .line 281
    .line 282
    iget-object v5, v5, Lhdo;->g:Leil;

    .line 283
    .line 284
    invoke-interface {v5}, Leil;->f()V

    .line 285
    .line 286
    .line 287
    :cond_d
    const/4 v5, 0x0

    .line 288
    iput-boolean v5, v2, Lhdh;->h:Z

    .line 289
    .line 290
    invoke-static {v2}, Lwr;->w(Lbrc;)Z

    .line 291
    .line 292
    .line 293
    move-result v5

    .line 294
    if-nez v5, :cond_13

    .line 295
    .line 296
    invoke-static {v2}, Lwr;->v(Lbrc;)Lbrc;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    if-eqz v5, :cond_13

    .line 301
    .line 302
    iget-object v6, v2, Lhdh;->c:Ljava/lang/String;

    .line 303
    .line 304
    invoke-interface {v5, v6}, Lbrc;->m(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_6

    .line 308
    .line 309
    :cond_e
    sget-object v10, Lbqw;->s:Lbqw;

    .line 310
    .line 311
    if-ne v6, v10, :cond_f

    .line 312
    .line 313
    iget-object v5, v5, Lbqx;->j:Landroid/graphics/Insets;

    .line 314
    .line 315
    if-eqz v5, :cond_13

    .line 316
    .line 317
    sget-object v6, Landroid/graphics/Insets;->NONE:Landroid/graphics/Insets;

    .line 318
    .line 319
    invoke-virtual {v6, v5}, Landroid/graphics/Insets;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    goto/16 :goto_6

    .line 323
    .line 324
    :cond_f
    iget-object v10, v5, Lbqx;->f:Lbqi;

    .line 325
    .line 326
    if-eqz v10, :cond_13

    .line 327
    .line 328
    sget-object v15, Lbqw;->m:Lbqw;

    .line 329
    .line 330
    if-ne v6, v15, :cond_11

    .line 331
    .line 332
    iget-object v5, v2, Lhdh;->d:Lbra;

    .line 333
    .line 334
    invoke-interface {v5, v10}, Lbra;->d(Lbqi;)Lhdg;

    .line 335
    .line 336
    .line 337
    move-result-object v5

    .line 338
    if-eqz v5, :cond_10

    .line 339
    .line 340
    iget-object v6, v2, Lhdh;->e:Lhdo;

    .line 341
    .line 342
    iget v15, v6, Lhdo;->t:I

    .line 343
    .line 344
    add-int/2addr v15, v1

    .line 345
    iput v15, v6, Lhdo;->t:I

    .line 346
    .line 347
    :cond_10
    if-nez v5, :cond_13

    .line 348
    .line 349
    sget-object v5, Lhdd;->a:Llph;

    .line 350
    .line 351
    invoke-virtual {v5}, Llpf;->l()Lloq;

    .line 352
    .line 353
    .line 354
    move-result-object v5

    .line 355
    const-string v6, "UpdateProcessorImpl.java"

    .line 356
    .line 357
    const-string v15, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/UpdateProcessorImpl"

    .line 358
    .line 359
    const-string v1, "handleUpdate"

    .line 360
    .line 361
    const/16 v0, 0x49

    .line 362
    .line 363
    invoke-interface {v5, v15, v1, v0, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Llpe;

    .line 368
    .line 369
    const-string v1, "Remove for unknown node %s"

    .line 370
    .line 371
    invoke-interface {v0, v1, v10}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    goto :goto_6

    .line 375
    :cond_11
    sget-object v0, Lbqw;->l:Lbqw;

    .line 376
    .line 377
    if-ne v6, v0, :cond_12

    .line 378
    .line 379
    iget-object v0, v5, Lbqx;->g:Lbqi;

    .line 380
    .line 381
    iget-object v1, v5, Lbqx;->h:Lbrb;

    .line 382
    .line 383
    iget-object v5, v5, Lbqx;->i:Lbqz;

    .line 384
    .line 385
    iget-object v6, v2, Lhdh;->e:Lhdo;

    .line 386
    .line 387
    iget v15, v6, Lhdo;->s:I

    .line 388
    .line 389
    const/16 v16, 0x1

    .line 390
    .line 391
    add-int/lit8 v15, v15, 0x1

    .line 392
    .line 393
    iput v15, v6, Lhdo;->s:I

    .line 394
    .line 395
    iget-object v6, v2, Lhdh;->d:Lbra;

    .line 396
    .line 397
    invoke-interface {v6, v10, v0, v1, v5}, Lbra;->e(Lbqi;Lbqi;Lbrb;Lbqz;)V

    .line 398
    .line 399
    .line 400
    goto :goto_6

    .line 401
    :cond_12
    sget-object v0, Lbqw;->n:Lbqw;

    .line 402
    .line 403
    if-ne v6, v0, :cond_13

    .line 404
    .line 405
    iget-object v0, v5, Lbqx;->i:Lbqz;

    .line 406
    .line 407
    iget-object v1, v2, Lhdh;->e:Lhdo;

    .line 408
    .line 409
    iget v5, v1, Lhdo;->u:I

    .line 410
    .line 411
    const/4 v6, 0x1

    .line 412
    add-int/2addr v5, v6

    .line 413
    iput v5, v1, Lhdo;->u:I

    .line 414
    .line 415
    iget-object v1, v2, Lhdh;->d:Lbra;

    .line 416
    .line 417
    invoke-interface {v1, v10, v0}, Lbra;->b(Lbqi;Lbqz;)Lhdg;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    if-nez v0, :cond_13

    .line 422
    .line 423
    sget-object v0, Lhdd;->a:Llph;

    .line 424
    .line 425
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    const-string v1, "UpdateProcessorImpl.java"

    .line 430
    .line 431
    const-string v5, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/UpdateProcessorImpl"

    .line 432
    .line 433
    const-string v15, "handleUpdate"

    .line 434
    .line 435
    const/16 v6, 0x59

    .line 436
    .line 437
    invoke-interface {v0, v5, v15, v6, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    check-cast v0, Llpe;

    .line 442
    .line 443
    const-string v1, "Update for unknown node %s"

    .line 444
    .line 445
    invoke-interface {v0, v1, v10}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    :cond_13
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 449
    .line 450
    move-object/from16 v0, p1

    .line 451
    .line 452
    const/4 v1, 0x1

    .line 453
    goto/16 :goto_4

    .line 454
    .line 455
    :cond_14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 456
    .line 457
    .line 458
    move-result-wide v0

    .line 459
    sub-long/2addr v0, v13

    .line 460
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    move-object v3, v2

    .line 465
    check-cast v3, Lhdo;

    .line 466
    .line 467
    iget-wide v3, v3, Lhdo;->j:J

    .line 468
    .line 469
    add-long/2addr v3, v0

    .line 470
    move-object v5, v2

    .line 471
    check-cast v5, Lhdo;

    .line 472
    .line 473
    iput-wide v3, v5, Lhdo;->j:J

    .line 474
    .line 475
    move-object v3, v2

    .line 476
    check-cast v3, Lhdo;

    .line 477
    .line 478
    iget-wide v3, v3, Lhdo;->h:J

    .line 479
    .line 480
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 481
    .line 482
    .line 483
    move-result-wide v3

    .line 484
    check-cast v2, Lhdo;

    .line 485
    .line 486
    iput-wide v3, v2, Lhdo;->h:J

    .line 487
    .line 488
    iget-wide v2, v7, Lhcx;->q:J

    .line 489
    .line 490
    add-long/2addr v2, v0

    .line 491
    iput-wide v2, v7, Lhcx;->q:J

    .line 492
    .line 493
    iget-wide v2, v7, Lhcx;->o:J

    .line 494
    .line 495
    cmp-long v2, v2, v0

    .line 496
    .line 497
    if-gez v2, :cond_16

    .line 498
    .line 499
    iput-wide v0, v7, Lhcx;->o:J

    .line 500
    .line 501
    goto :goto_7

    .line 502
    :cond_15
    if-nez v12, :cond_16

    .line 503
    .line 504
    sget-object v0, Lhcx;->b:Llph;

    .line 505
    .line 506
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    const-string v1, "PipelineImpl.java"

    .line 511
    .line 512
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 513
    .line 514
    const-string v3, "processUpdates"

    .line 515
    .line 516
    const/16 v4, 0xd6

    .line 517
    .line 518
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    check-cast v0, Llpe;

    .line 523
    .line 524
    const-string v1, " --- unknown session: %s"

    .line 525
    .line 526
    invoke-interface {v0, v1, v11}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    :cond_16
    :goto_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 530
    .line 531
    .line 532
    move-result-wide v16

    .line 533
    sget-object v5, Leqp;->a:Ldyt;

    .line 534
    .line 535
    sget-object v6, Leqp;->b:Leqp;

    .line 536
    .line 537
    move-object/from16 v1, p0

    .line 538
    .line 539
    move-object v2, v11

    .line 540
    move-object v3, v12

    .line 541
    move-object/from16 v4, p1

    .line 542
    .line 543
    invoke-direct/range {v1 .. v6}, Lhcx;->t(Ljava/lang/String;Lhda;Lbqy;Ldyt;Ldyw;)V

    .line 544
    .line 545
    .line 546
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 547
    .line 548
    .line 549
    move-result-wide v0

    .line 550
    sub-long v2, v0, v13

    .line 551
    .line 552
    iget-wide v4, v7, Lhcx;->r:J

    .line 553
    .line 554
    add-long/2addr v4, v2

    .line 555
    iput-wide v4, v7, Lhcx;->r:J

    .line 556
    .line 557
    iget-wide v4, v7, Lhcx;->p:J

    .line 558
    .line 559
    cmp-long v4, v4, v2

    .line 560
    .line 561
    if-gez v4, :cond_17

    .line 562
    .line 563
    iput-wide v2, v7, Lhcx;->p:J

    .line 564
    .line 565
    :cond_17
    if-eqz v12, :cond_18

    .line 566
    .line 567
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 568
    .line 569
    .line 570
    move-result-object v2

    .line 571
    check-cast v2, Lhdo;

    .line 572
    .line 573
    iget-object v2, v2, Lhdo;->e:Leil;

    .line 574
    .line 575
    invoke-interface {v2}, Leil;->f()V

    .line 576
    .line 577
    .line 578
    sub-long v0, v0, v16

    .line 579
    .line 580
    invoke-interface {v12}, Lhda;->g()Lbrd;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    move-object v3, v2

    .line 585
    check-cast v3, Lhdo;

    .line 586
    .line 587
    iget-wide v3, v3, Lhdo;->k:J

    .line 588
    .line 589
    add-long/2addr v3, v0

    .line 590
    move-object v5, v2

    .line 591
    check-cast v5, Lhdo;

    .line 592
    .line 593
    iput-wide v3, v5, Lhdo;->k:J

    .line 594
    .line 595
    move-object v3, v2

    .line 596
    check-cast v3, Lhdo;

    .line 597
    .line 598
    iget-wide v3, v3, Lhdo;->i:J

    .line 599
    .line 600
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 601
    .line 602
    .line 603
    move-result-wide v0

    .line 604
    check-cast v2, Lhdo;

    .line 605
    .line 606
    iput-wide v0, v2, Lhdo;->i:J

    .line 607
    .line 608
    :cond_18
    iget-object v0, v7, Lhcx;->m:Lhcn;

    .line 609
    .line 610
    const/4 v1, 0x0

    .line 611
    invoke-virtual {v0, v1}, Lhcn;->r(Lbqu;)V

    .line 612
    .line 613
    .line 614
    invoke-static {}, Lhdo;->f()V

    .line 615
    .line 616
    .line 617
    const/4 v5, 0x0

    .line 618
    :goto_8
    if-ge v5, v9, :cond_1a

    .line 619
    .line 620
    invoke-virtual {v8, v5}, Llgq;->get(I)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    check-cast v0, Lbqx;

    .line 625
    .line 626
    iget-object v0, v0, Lbqx;->a:Lbqw;

    .line 627
    .line 628
    sget-object v1, Lbqw;->i:Lbqw;

    .line 629
    .line 630
    if-ne v0, v1, :cond_19

    .line 631
    .line 632
    invoke-virtual {v7, v11}, Lhcx;->i(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    :cond_19
    add-int/lit8 v5, v5, 0x1

    .line 636
    .line 637
    goto :goto_8

    .line 638
    :cond_1a
    const/4 v0, 0x0

    .line 639
    invoke-direct {v7, v0}, Lhcx;->o(Z)V

    .line 640
    .line 641
    .line 642
    invoke-direct/range {p0 .. p0}, Lhcx;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 643
    .line 644
    .line 645
    monitor-exit p0

    .line 646
    return-void

    .line 647
    :catchall_0
    move-exception v0

    .line 648
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 649
    throw v0
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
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
.end method

.method public final synthetic d()V
    .locals 1

    .line 1
    sget-object v0, Lbqt;->a:Lbqs;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lhcl;->e(Lbqs;)V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final declared-synchronized e(Lbqs;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->f:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lhcx;->p()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw p1
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final declared-synchronized f(Lbqu;Ldyt;Ldyw;)Z
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 3
    .line 4
    iget-object v0, v0, Lggp;->a:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :cond_0
    :goto_0
    move-object v4, v1

    .line 16
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lhda;

    .line 27
    .line 28
    instance-of v2, v1, Lhdh;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    check-cast v1, Lhdh;

    .line 33
    .line 34
    iget-object v2, v1, Lhdh;->b:Lbqu;

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_3

    .line 41
    .line 42
    iget v3, p1, Lbqu;->c:I

    .line 43
    .line 44
    const/4 v5, -0x1

    .line 45
    if-eq v3, v5, :cond_2

    .line 46
    .line 47
    iget v3, v2, Lbqu;->c:I

    .line 48
    .line 49
    if-ne v3, v5, :cond_1

    .line 50
    .line 51
    :cond_2
    iget-object v3, p1, Lbqu;->b:Landroid/content/ComponentName;

    .line 52
    .line 53
    iget-object v2, v2, Lbqu;->b:Landroid/content/ComponentName;

    .line 54
    .line 55
    invoke-virtual {v3, v2}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_1

    .line 60
    .line 61
    :cond_3
    if-eqz v4, :cond_0

    .line 62
    .line 63
    iget-wide v2, v1, Lhdh;->g:J

    .line 64
    .line 65
    iget-wide v5, v4, Lhdh;->g:J

    .line 66
    .line 67
    cmp-long v2, v2, v5

    .line 68
    .line 69
    if-lez v2, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_4
    if-nez v4, :cond_5

    .line 73
    .line 74
    sget-object p2, Lhcx;->b:Llph;

    .line 75
    .line 76
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const-string p3, "PipelineImpl.java"

    .line 81
    .line 82
    const-string v0, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 83
    .line 84
    const-string v1, "requestProcessingAnnotation"

    .line 85
    .line 86
    const/16 v2, 0xff

    .line 87
    .line 88
    invoke-interface {p2, v0, v1, v2, p3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    check-cast p2, Llpe;

    .line 93
    .line 94
    const-string p3, "Cannot find task for the taskKey: %s"

    .line 95
    .line 96
    invoke-interface {p2, p3, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    monitor-exit p0

    .line 100
    const/4 p0, 0x0

    .line 101
    return p0

    .line 102
    :cond_5
    :try_start_1
    invoke-static {}, Lbqx;->a()Lbqv;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    sget-object v0, Lbqw;->r:Lbqw;

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Lbqv;->c(Lbqw;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Lbqv;->a()Lbqx;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iget-object v0, v4, Lhdh;->c:Ljava/lang/String;

    .line 116
    .line 117
    invoke-static {v0}, Lbqy;->a(Ljava/lang/String;)Lhtg;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {p1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {v0, p1}, Lhtg;->e(Ljava/util/List;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Lhtg;->c()Lbqy;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    iget-object v3, v4, Lhdh;->c:Ljava/lang/String;

    .line 133
    .line 134
    move-object v2, p0

    .line 135
    move-object v6, p2

    .line 136
    move-object v7, p3

    .line 137
    invoke-direct/range {v2 .. v7}, Lhcx;->t(Ljava/lang/String;Lhda;Lbqy;Ldyt;Ldyw;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    .line 139
    .line 140
    monitor-exit p0

    .line 141
    const/4 p0, 0x1

    .line 142
    return p0

    .line 143
    :catchall_0
    move-exception p1

    .line 144
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 145
    throw p1
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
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
.end method

.method public final declared-synchronized g(Ljava/io/PrintWriter;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->x:Lpac;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v0, "connected (working)"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v0, "NOT connected (ERROR!)"

    .line 10
    .line 11
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Service connection: %s\n\n"

    .line 16
    .line 17
    invoke-virtual {p1, v1, v0}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 21
    .line 22
    invoke-virtual {v0}, Lggp;->g()Ljava/util/Collection;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lhda;

    .line 41
    .line 42
    invoke-interface {v1}, Lhda;->s()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v0, p0, Lhcx;->n:Lhcp;

    .line 47
    .line 48
    iget-object v1, v0, Lhcp;->b:Llgy;

    .line 49
    .line 50
    iget-object v1, v0, Lhcp;->a:Ljava/util/Map;

    .line 51
    .line 52
    iget-object v0, v0, Lhcp;->c:Lecm;

    .line 53
    .line 54
    iget-object v1, v0, Lecm;->b:Llhz;

    .line 55
    .line 56
    invoke-virtual {v1}, Llhz;->size()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const-string v2, "---- Allowlisted packages (%d in total):%n"

    .line 69
    .line 70
    invoke-virtual {p1, v2, v1}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 71
    .line 72
    .line 73
    iget-object v1, v0, Lecm;->b:Llhz;

    .line 74
    .line 75
    invoke-static {v1}, Llgq;->x(Ljava/lang/Iterable;)Llgq;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    move-object v2, v1

    .line 80
    check-cast v2, Llmc;

    .line 81
    .line 82
    iget v2, v2, Llmc;->c:I

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    :goto_2
    if-ge v3, v2, :cond_2

    .line 86
    .line 87
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ljava/lang/String;

    .line 92
    .line 93
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const-string v5, " - %s/*%n"

    .line 98
    .line 99
    invoke-virtual {p1, v5, v4}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 100
    .line 101
    .line 102
    add-int/lit8 v3, v3, 0x1

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_2
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 106
    .line 107
    .line 108
    iget-object v1, v0, Lecm;->c:Llhz;

    .line 109
    .line 110
    invoke-virtual {v1}, Llhz;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const-string v2, "---- Allowlisted components (%d in total):%n"

    .line 123
    .line 124
    invoke-virtual {p1, v2, v1}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 125
    .line 126
    .line 127
    iget-object v0, v0, Lecm;->c:Llhz;

    .line 128
    .line 129
    invoke-virtual {v0}, Llhz;->br()Llnq;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_3

    .line 138
    .line 139
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Landroid/content/ComponentName;

    .line 144
    .line 145
    invoke-virtual {v1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const-string v2, " - %s/%s%n"

    .line 158
    .line 159
    invoke-virtual {p1, v2, v1}, Ljava/io/PrintWriter;->printf(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_3
    monitor-exit p0

    .line 164
    return-void

    .line 165
    :catchall_0
    move-exception p1

    .line 166
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 167
    throw p1
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final declared-synchronized h(Lpac;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lhcx;->x:Lpac;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lhcx;->w:Lndp;

    .line 7
    .line 8
    iput-object p0, p1, Lndp;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object p1, p0, Lhcx;->d:Lhcq;

    .line 11
    .line 12
    invoke-virtual {p1}, Lhcq;->a()Lhcp;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lhcx;->n:Lhcp;

    .line 17
    .line 18
    iget-object p1, p1, Lhcp;->c:Lecm;

    .line 19
    .line 20
    invoke-direct {p0, p1}, Lhcx;->q(Lecm;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lhcx;->j:Lhdo;

    .line 24
    .line 25
    invoke-virtual {p1}, Lhdo;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :cond_0
    :try_start_1
    iget-object p1, p0, Lhcx;->n:Lhcp;

    .line 31
    .line 32
    invoke-virtual {p1}, Lhcp;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    move-object v6, p1

    .line 38
    :try_start_2
    sget-object p1, Lhcx;->b:Llph;

    .line 39
    .line 40
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "Failed to release AnnotatorProcessor"

    .line 45
    .line 46
    const-string v5, "PipelineImpl.java"

    .line 47
    .line 48
    const-string v2, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 49
    .line 50
    const-string v3, "setConnectorCallback"

    .line 51
    .line 52
    const/16 v4, 0x17e

    .line 53
    .line 54
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    iget-object p1, p0, Lhcx;->j:Lhdo;

    .line 58
    .line 59
    invoke-virtual {p1}, Lhdo;->e()V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lhcx;->w:Lndp;

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    iput-object v0, p1, Lndp;->a:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    .line 67
    monitor-exit p0

    .line 68
    return-void

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 71
    throw p1
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final declared-synchronized i(Ljava/lang/String;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lhcx;->u:Lggp;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lggp;->f(Ljava/lang/String;)Lhda;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    invoke-interface {p1}, Lhda;->i()Llhz;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1}, Lwr;->v(Lbrc;)Lbrc;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-ge v0, p1, :cond_4

    .line 33
    .line 34
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lbrc;

    .line 39
    .line 40
    instance-of v4, v3, Lhdh;

    .line 41
    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v4, p0, Lhcx;->u:Lggp;

    .line 46
    .line 47
    invoke-interface {v3}, Lbrc;->k()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iget-object v4, v4, Lggp;->a:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-interface {v4, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lhda;

    .line 58
    .line 59
    if-eqz v3, :cond_3

    .line 60
    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    invoke-interface {v3}, Lhda;->k()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-interface {v1, v4}, Lbrc;->m(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    sget-object v4, Lhcx;->b:Llph;

    .line 71
    .line 72
    invoke-virtual {v4}, Llpf;->m()Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-string v5, "PipelineImpl.java"

    .line 77
    .line 78
    const-string v6, "com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/PipelineImpl"

    .line 79
    .line 80
    const-string v7, "destroyTask"

    .line 81
    .line 82
    const/16 v8, 0x257

    .line 83
    .line 84
    invoke-interface {v4, v6, v7, v8, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Llpe;

    .line 89
    .line 90
    invoke-interface {v3}, Lhda;->d()Lbqu;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-interface {v3}, Lhda;->k()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    const-string v7, "TaskState.DESTROYED for %s/%s"

    .line 99
    .line 100
    invoke-interface {v4, v7, v5, v6}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, v3}, Lhcx;->m(Lhda;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    :cond_3
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    :goto_2
    monitor-exit p0

    .line 110
    return-void

    .line 111
    :catchall_0
    move-exception p1

    .line 112
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    throw p1
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
