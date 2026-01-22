.class public final Luj;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/lang/ThreadLocal;

.field public static final b:Ljava/util/WeakHashMap;

.field public static final c:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Luj;->a:Ljava/lang/ThreadLocal;

    .line 7
    .line 8
    new-instance v0, Ljava/util/WeakHashMap;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Ljava/util/WeakHashMap;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Luj;->b:Ljava/util/WeakHashMap;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Luj;->c:Ljava/lang/Object;

    .line 22
    .line 23
    return-void
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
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
.end method

.method public static a(Landroid/content/Context;ILandroid/util/TypedValue;ILui;ZZ)Landroid/graphics/Typeface;
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {v1, p1, p2, v0}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 7
    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p2

    .line 11
    move v3, p1

    .line 12
    move v4, p3

    .line 13
    move-object v5, p4

    .line 14
    move v6, p5

    .line 15
    move v7, p6

    .line 16
    invoke-static/range {v0 .. v7}, Luj;->b(Landroid/content/Context;Landroid/content/res/Resources;Landroid/util/TypedValue;IILui;ZZ)Landroid/graphics/Typeface;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    if-nez p4, :cond_1

    .line 23
    .line 24
    if-eqz p6, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p0, Landroid/content/res/Resources$NotFoundException;

    .line 28
    .line 29
    new-instance p2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string p3, "Font resource ID #0x"

    .line 32
    .line 33
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p1, " could not be retrieved."

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_1
    :goto_0
    return-object p0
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
    .line 70
    .line 71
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

.method private static b(Landroid/content/Context;Landroid/content/res/Resources;Landroid/util/TypedValue;IILui;ZZ)Landroid/graphics/Typeface;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    .line 1
    iget-object v6, v2, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    if-eqz v6, :cond_38

    .line 2
    iget-object v6, v2, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    invoke-interface {v6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "res/"

    .line 3
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    const/4 v8, -0x3

    const/4 v9, 0x0

    if-nez v7, :cond_1

    if-eqz v5, :cond_0

    .line 4
    invoke-virtual {v5, v8}, Lui;->c(I)V

    :cond_0
    return-object v9

    .line 5
    :cond_1
    iget v7, v2, Landroid/util/TypedValue;->assetCookie:I

    sget-object v10, Luo;->a:Lpz;

    .line 6
    invoke-static {v1, v3, v6, v7, v4}, Luo;->a(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v10, v7}, Lpz;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/graphics/Typeface;

    if-eqz v7, :cond_3

    if-eqz v5, :cond_2

    .line 7
    invoke-virtual {v5, v7}, Lui;->d(Landroid/graphics/Typeface;)V

    :cond_2
    return-object v7

    :cond_3
    if-eqz p7, :cond_4

    return-object v9

    .line 8
    :cond_4
    :try_start_0
    invoke-virtual {v6}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v7

    const-string v10, ".xml"

    invoke-virtual {v7, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_33

    .line 9
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v7

    .line 10
    :goto_0
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v10

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eq v10, v11, :cond_6

    if-eq v10, v12, :cond_5

    goto :goto_0

    .line 11
    :cond_5
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v1, "No start tag found"

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    const-string v10, "font-family"

    .line 12
    invoke-interface {v7, v11, v9, v10}, Lorg/xmlpull/v1/XmlPullParser;->require(ILjava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v10

    const-string v13, "font-family"

    .line 14
    invoke-virtual {v10, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    const/4 v13, 0x0

    if-eqz v10, :cond_1a

    .line 15
    invoke-static {v7}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v10

    .line 16
    sget-object v14, Ltj;->b:[I

    invoke-virtual {v1, v10, v14}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v10

    .line 17
    invoke-virtual {v10, v13}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x5

    .line 18
    invoke-virtual {v10, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x6

    .line 19
    invoke-virtual {v10, v9}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v15

    .line 20
    invoke-virtual {v10, v11}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 21
    invoke-virtual {v10, v12, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    const/4 v13, 0x3

    .line 22
    invoke-virtual {v10, v13, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v19

    const/16 v12, 0x1f4

    const/4 v13, 0x4

    .line 23
    invoke-virtual {v10, v13, v12}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v20

    const/4 v12, 0x7

    .line 24
    invoke-virtual {v10, v12}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 25
    invoke-virtual {v10}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz v14, :cond_e

    if-eqz v8, :cond_e

    if-eqz v15, :cond_e

    .line 26
    :goto_1
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v10

    const/4 v12, 0x3

    if-eq v10, v12, :cond_7

    .line 27
    invoke-static {v7}, Lta;->A(Lorg/xmlpull/v1/XmlPullParser;)V

    goto :goto_1

    :cond_7
    if-nez v11, :cond_8

    .line 28
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v7

    goto :goto_4

    .line 29
    :cond_8
    invoke-virtual {v1, v11}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    move-result-object v7
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4

    .line 30
    :try_start_1
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->length()I

    move-result v10

    if-nez v10, :cond_a

    .line 31
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :cond_9
    :goto_2
    :try_start_2
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V
    :try_end_2
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    move-object v7, v10

    goto :goto_4

    :cond_a
    :try_start_3
    new-instance v10, Ljava/util/ArrayList;

    .line 33
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    const/4 v12, 0x0

    .line 34
    invoke-virtual {v7, v12}, Landroid/content/res/TypedArray;->getType(I)I

    move-result v13

    const/4 v12, 0x1

    if-ne v13, v12, :cond_c

    const/4 v11, 0x0

    .line 35
    :goto_3
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->length()I

    move-result v12

    if-ge v11, v12, :cond_9

    const/4 v12, 0x0

    .line 36
    invoke-virtual {v7, v11, v12}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    if-eqz v13, :cond_b

    .line 37
    invoke-virtual {v1, v13}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Lta;->z([Ljava/lang/String;)Ljava/util/List;

    move-result-object v12

    invoke-interface {v10, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_b
    add-int/lit8 v11, v11, 0x1

    goto :goto_3

    .line 38
    :cond_c
    invoke-virtual {v1, v11}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lta;->z([Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_2

    :goto_4
    if-eqz v9, :cond_d

    .line 39
    :try_start_4
    new-instance v10, Lvc;

    .line 40
    invoke-direct {v10, v14, v8, v9, v7}, Lvc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    move-object/from16 v18, v10

    goto :goto_5

    :cond_d
    const/16 v18, 0x0

    :goto_5
    new-instance v9, Lue;

    new-instance v10, Lvc;

    .line 41
    invoke-direct {v10, v14, v8, v15, v7}, Lvc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    move-object/from16 v16, v9

    move-object/from16 v17, v10

    invoke-direct/range {v16 .. v21}, Lue;-><init>(Lvc;Lvc;IILjava/lang/String;)V

    goto/16 :goto_d

    :catchall_0
    move-exception v0

    .line 42
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    .line 43
    throw v0

    .line 44
    :cond_e
    new-instance v8, Ljava/util/ArrayList;

    .line 45
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 46
    :cond_f
    :goto_6
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v9

    const/4 v10, 0x3

    if-eq v9, v10, :cond_18

    .line 47
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v9

    const/4 v10, 0x2

    if-ne v9, v10, :cond_f

    .line 48
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v9

    const-string v11, "font"

    .line 49
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_17

    .line 50
    invoke-static {v7}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v9

    sget-object v11, Ltj;->c:[I

    .line 51
    invoke-virtual {v1, v9, v11}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v9

    const/16 v11, 0x8

    .line 52
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v14

    const/4 v15, 0x1

    if-eq v15, v14, :cond_10

    move v11, v15

    :cond_10
    const/16 v14, 0x190

    .line 53
    invoke-virtual {v9, v11, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v23

    const/4 v11, 0x6

    .line 54
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v14

    if-eq v15, v14, :cond_11

    move v14, v10

    goto :goto_7

    :cond_11
    move v14, v11

    :goto_7
    const/4 v10, 0x0

    .line 55
    invoke-virtual {v9, v14, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v14

    if-ne v14, v15, :cond_12

    move/from16 v24, v15

    goto :goto_8

    :cond_12
    const/16 v24, 0x0

    :goto_8
    const/16 v10, 0x9

    .line 56
    invoke-virtual {v9, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v14

    if-eq v15, v14, :cond_13

    const/4 v10, 0x3

    .line 57
    :cond_13
    invoke-virtual {v9, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v14

    if-eq v15, v14, :cond_14

    move v14, v13

    goto :goto_9

    :cond_14
    move v14, v12

    .line 58
    :goto_9
    invoke-virtual {v9, v14}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v25

    const/4 v14, 0x0

    .line 59
    invoke-virtual {v9, v10, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v26

    const/4 v10, 0x5

    .line 60
    invoke-virtual {v9, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    if-eq v15, v11, :cond_15

    move v11, v14

    goto :goto_a

    :cond_15
    move v11, v10

    .line 61
    :goto_a
    invoke-virtual {v9, v11, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v27

    .line 62
    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 63
    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    .line 64
    :goto_b
    invoke-interface {v7}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v9

    const/4 v11, 0x3

    if-eq v9, v11, :cond_16

    .line 65
    invoke-static {v7}, Lta;->A(Lorg/xmlpull/v1/XmlPullParser;)V

    goto :goto_b

    :cond_16
    new-instance v9, Lvh;

    move-object/from16 v22, v9

    invoke-direct/range {v22 .. v27}, Lvh;-><init>(IZLjava/lang/String;II)V

    .line 66
    invoke-interface {v8, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :cond_17
    const/4 v10, 0x5

    const/4 v11, 0x3

    .line 67
    invoke-static {v7}, Lta;->A(Lorg/xmlpull/v1/XmlPullParser;)V

    goto/16 :goto_6

    .line 68
    :cond_18
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_19

    goto :goto_c

    :cond_19
    new-instance v7, Lbdx;

    const/4 v9, 0x0

    new-array v10, v9, [Lvh;

    .line 69
    invoke-interface {v8, v10}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Lvh;

    const/4 v9, 0x0

    invoke-direct {v7, v8, v9}, Lbdx;-><init>(Ljava/lang/Object;[B)V

    move-object v9, v7

    goto :goto_d

    .line 70
    :cond_1a
    invoke-static {v7}, Lta;->A(Lorg/xmlpull/v1/XmlPullParser;)V

    :goto_c
    const/4 v9, 0x0

    :goto_d
    if-nez v9, :cond_1c

    .line 71
    const-string v0, "ResourcesCompat"

    const-string v1, "Failed to find font-family tag"

    .line 72
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz v5, :cond_1b

    const/4 v1, -0x3

    .line 73
    invoke-virtual {v5, v1}, Lui;->c(I)V

    :cond_1b
    const/4 v1, 0x0

    return-object v1

    .line 74
    :cond_1c
    iget v2, v2, Landroid/util/TypedValue;->assetCookie:I

    instance-of v7, v9, Lue;

    if-eqz v7, :cond_2c

    .line 75
    check-cast v9, Lue;

    iget-object v7, v9, Lue;->e:Ljava/lang/String;

    if-eqz v7, :cond_1e

    .line 76
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_1d

    goto :goto_e

    :cond_1d
    const/4 v8, 0x0

    .line 77
    invoke-static {v7, v8}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v7

    sget-object v10, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 78
    invoke-static {v10, v8}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v10

    if-eqz v7, :cond_1e

    .line 79
    invoke-virtual {v7, v10}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1f

    :cond_1e
    :goto_e
    const/4 v7, 0x0

    :cond_1f
    if-eqz v7, :cond_20

    if-eqz v5, :cond_32

    .line 80
    invoke-virtual {v5, v7}, Lui;->d(Landroid/graphics/Typeface;)V

    goto/16 :goto_1b

    :cond_20
    if-eqz p6, :cond_21

    iget v7, v9, Lue;->d:I

    if-nez v7, :cond_22

    goto :goto_f

    :cond_21
    if-nez v5, :cond_22

    :goto_f
    const/4 v7, 0x1

    goto :goto_10

    :cond_22
    const/4 v7, 0x0

    :goto_10
    const/4 v8, -0x1

    if-eqz p6, :cond_23

    iget v10, v9, Lue;->c:I

    goto :goto_11

    :cond_23
    move v10, v8

    .line 81
    :goto_11
    invoke-static {}, Lui;->e()Landroid/os/Handler;

    move-result-object v11

    new-instance v12, Lbdx;

    const/4 v13, 0x0

    invoke-direct {v12, v5, v13}, Lbdx;-><init>(Ljava/lang/Object;[B)V

    iget-object v13, v9, Lue;->b:Lvc;

    if-eqz v13, :cond_24

    iget-object v9, v9, Lue;->a:Lvc;

    filled-new-array {v9, v13}, [Ljava/lang/Object;

    move-result-object v9

    .line 82
    invoke-static {v9}, Lta;->L([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    goto :goto_12

    .line 83
    :cond_24
    iget-object v9, v9, Lue;->a:Lvc;

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    .line 84
    invoke-static {v9}, Lta;->L([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 85
    :goto_12
    new-instance v13, Labs;

    new-instance v14, Lvk;

    invoke-direct {v14, v11}, Lvk;-><init>(Landroid/os/Handler;)V

    invoke-direct {v13, v12, v14}, Labs;-><init>(Lbdx;Ljava/util/concurrent/Executor;)V

    if-eqz v7, :cond_28

    .line 86
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v7

    const/4 v11, 0x1

    if-gt v7, v11, :cond_27

    const/4 v7, 0x0

    .line 87
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lvc;

    sget-object v9, Lvg;->a:Lpz;

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v9

    .line 88
    invoke-static {v9}, Lwl;->x([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    .line 89
    invoke-static {v9, v4}, Lvg;->a(Ljava/util/List;I)Ljava/lang/String;

    move-result-object v9

    sget-object v11, Lvg;->a:Lpz;

    .line 90
    invoke-virtual {v11, v9}, Lpz;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/graphics/Typeface;

    if-eqz v11, :cond_25

    new-instance v0, Lkpr;

    invoke-direct {v0, v11}, Lkpr;-><init>(Landroid/graphics/Typeface;)V

    .line 91
    invoke-virtual {v13, v0}, Labs;->f(Lkpr;)V

    move-object v9, v11

    goto/16 :goto_1a

    :cond_25
    if-ne v10, v8, :cond_26

    .line 92
    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    .line 93
    invoke-static {v7}, Lwl;->x([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    .line 94
    invoke-static {v9, v0, v7, v4}, Lvg;->b(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Lkpr;

    move-result-object v0

    .line 95
    invoke-virtual {v13, v0}, Labs;->f(Lkpr;)V

    iget-object v0, v0, Lkpr;->b:Ljava/lang/Object;

    :goto_13
    move-object v9, v0

    goto/16 :goto_1a

    :cond_26
    new-instance v8, Lvd;

    invoke-direct {v8, v9, v0, v7, v4}, Lvd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvc;I)V
    :try_end_4
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    :try_start_5
    sget-object v0, Lvg;->b:Ljava/util/concurrent/ExecutorService;

    .line 96
    invoke-static {v0, v8, v10}, Lwl;->v(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Callable;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkpr;

    .line 97
    invoke-virtual {v13, v0}, Labs;->f(Lkpr;)V

    .line 98
    iget-object v0, v0, Lkpr;->b:Ljava/lang/Object;
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_5 .. :try_end_5} :catch_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_13

    .line 99
    :catch_0
    :try_start_6
    new-instance v0, Lkpr;

    const/4 v7, -0x3

    const/4 v8, 0x0

    invoke-direct {v0, v7, v8}, Lkpr;-><init>(I[B)V

    .line 100
    invoke-virtual {v13, v0}, Labs;->f(Lkpr;)V

    goto :goto_14

    .line 101
    :cond_27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Fallbacks with blocking fetches are not supported for performance reasons"

    .line 102
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 103
    :cond_28
    invoke-static {v9, v4}, Lvg;->a(Ljava/util/List;I)Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lvg;->a:Lpz;

    .line 104
    invoke-virtual {v8, v7}, Lpz;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/graphics/Typeface;

    if-eqz v8, :cond_29

    new-instance v0, Lkpr;

    invoke-direct {v0, v8}, Lkpr;-><init>(Landroid/graphics/Typeface;)V

    .line 105
    invoke-virtual {v13, v0}, Labs;->f(Lkpr;)V

    move-object v9, v8

    goto/16 :goto_1a

    :cond_29
    new-instance v8, Lvf;

    const/4 v10, 0x1

    invoke-direct {v8, v13, v10}, Lvf;-><init>(Ljava/lang/Object;I)V

    sget-object v10, Lvg;->c:Ljava/lang/Object;

    .line 106
    monitor-enter v10
    :try_end_6
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    :try_start_7
    sget-object v11, Lvg;->d:Lqa;

    .line 107
    invoke-virtual {v11, v7}, Lqa;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/ArrayList;

    if-eqz v11, :cond_2a

    .line 108
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    monitor-exit v10

    :goto_14
    const/4 v9, 0x0

    goto/16 :goto_1a

    :cond_2a
    new-instance v11, Ljava/util/ArrayList;

    .line 110
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 111
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v8, Lvg;->d:Lqa;

    .line 112
    invoke-virtual {v8, v7, v11}, Lqa;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    monitor-exit v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    new-instance v8, Lve;

    invoke-direct {v8, v7, v0, v9, v4}, Lve;-><init>(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)V

    sget-object v0, Lvg;->b:Ljava/util/concurrent/ExecutorService;

    new-instance v9, Lvf;

    const/4 v10, 0x0

    invoke-direct {v9, v7, v10}, Lvf;-><init>(Ljava/lang/Object;I)V

    .line 114
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v7

    if-nez v7, :cond_2b

    new-instance v7, Landroid/os/Handler;

    .line 115
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v10

    invoke-direct {v7, v10}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    goto :goto_15

    .line 116
    :cond_2b
    new-instance v7, Landroid/os/Handler;

    .line 117
    invoke-direct {v7}, Landroid/os/Handler;-><init>()V

    .line 118
    :goto_15
    new-instance v10, Lvm;

    invoke-direct {v10, v7, v8, v9}, Lvm;-><init>(Landroid/os/Handler;Ljava/util/concurrent/Callable;Lvp;)V

    .line 119
    invoke-interface {v0, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_8
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_8 .. :try_end_8} :catch_5
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_4

    goto :goto_14

    :catchall_1
    move-exception v0

    .line 120
    :try_start_9
    monitor-exit v10
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    throw v0

    :cond_2c
    const/4 v10, 0x0

    .line 121
    check-cast v9, Lbdx;
    :try_end_a
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_a .. :try_end_a} :catch_5
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4

    :try_start_b
    iget-object v0, v9, Lbdx;->a:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, [Lvh;

    .line 122
    array-length v7, v7

    move v13, v10

    const/4 v9, 0x0

    :goto_16
    if-ge v13, v7, :cond_2e

    move-object v8, v0

    check-cast v8, [Lvh;

    aget-object v8, v8, v13
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2

    .line 123
    :try_start_c
    new-instance v10, Landroid/graphics/fonts/Font$Builder;

    iget v11, v8, Lvh;->d:I

    invoke-direct {v10, v1, v11}, Landroid/graphics/fonts/Font$Builder;-><init>(Landroid/content/res/Resources;I)V

    iget v11, v8, Lvh;->b:I

    .line 124
    invoke-virtual {v10, v11}, Landroid/graphics/fonts/Font$Builder;->setWeight(I)Landroid/graphics/fonts/Font$Builder;

    move-result-object v10

    iget-boolean v11, v8, Lvh;->c:Z

    .line 125
    invoke-virtual {v10, v11}, Landroid/graphics/fonts/Font$Builder;->setSlant(I)Landroid/graphics/fonts/Font$Builder;

    move-result-object v10

    iget v11, v8, Lvh;->a:I

    .line 126
    invoke-virtual {v10, v11}, Landroid/graphics/fonts/Font$Builder;->setTtcIndex(I)Landroid/graphics/fonts/Font$Builder;

    move-result-object v10

    iget-object v8, v8, Lvh;->e:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    .line 127
    invoke-virtual {v10, v8}, Landroid/graphics/fonts/Font$Builder;->setFontVariationSettings(Ljava/lang/String;)Landroid/graphics/fonts/Font$Builder;

    move-result-object v8

    .line 128
    invoke-virtual {v8}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    move-result-object v8

    if-nez v9, :cond_2d

    .line 129
    new-instance v10, Landroid/graphics/fonts/FontFamily$Builder;

    invoke-direct {v10, v8}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    move-object v9, v10

    goto :goto_17

    .line 130
    :cond_2d
    invoke-virtual {v9, v8}, Landroid/graphics/fonts/FontFamily$Builder;->addFont(Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/FontFamily$Builder;
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_1
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_2

    :catch_1
    :goto_17
    add-int/lit8 v13, v13, 0x1

    goto :goto_16

    :cond_2e
    if-nez v9, :cond_2f

    goto :goto_18

    .line 131
    :cond_2f
    :try_start_d
    invoke-virtual {v9}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    move-result-object v0

    .line 132
    new-instance v7, Landroid/graphics/Typeface$CustomFallbackBuilder;

    invoke-direct {v7, v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 133
    invoke-static {v0, v4}, Lta;->J(Landroid/graphics/fonts/FontFamily;I)Landroid/graphics/fonts/Font;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/fonts/Font;->getStyle()Landroid/graphics/fonts/FontStyle;

    move-result-object v0

    invoke-virtual {v7, v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    move-result-object v0

    .line 134
    invoke-virtual {v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    move-result-object v9
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_2

    goto :goto_19

    :catch_2
    move-exception v0

    .line 135
    :try_start_e
    const-string v7, "Font load failed"

    const-string v8, "TypefaceCompatApi29Impl"

    .line 136
    invoke-static {v8, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_18
    const/4 v9, 0x0

    :goto_19
    if-eqz v5, :cond_31

    if-eqz v9, :cond_30

    .line 137
    invoke-virtual {v5, v9}, Lui;->d(Landroid/graphics/Typeface;)V

    goto :goto_1a

    :cond_30
    const/4 v7, -0x3

    .line 138
    invoke-virtual {v5, v7}, Lui;->c(I)V

    :cond_31
    :goto_1a
    move-object v7, v9

    if-eqz v7, :cond_32

    .line 139
    sget-object v0, Luo;->a:Lpz;

    .line 140
    invoke-static {v1, v3, v6, v2, v4}, Luo;->a(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v7}, Lpz;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_e
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_e .. :try_end_e} :catch_5
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_4

    .line 141
    :cond_32
    :goto_1b
    check-cast v7, Landroid/graphics/Typeface;

    return-object v7

    .line 142
    :cond_33
    :try_start_f
    iget v2, v2, Landroid/util/TypedValue;->assetCookie:I
    :try_end_f
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_f .. :try_end_f} :catch_5
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_4

    .line 143
    :try_start_10
    new-instance v0, Landroid/graphics/fonts/Font$Builder;

    invoke-direct {v0, v1, v3}, Landroid/graphics/fonts/Font$Builder;-><init>(Landroid/content/res/Resources;I)V

    invoke-virtual {v0}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    move-result-object v0

    .line 144
    new-instance v7, Landroid/graphics/fonts/FontFamily$Builder;

    invoke-direct {v7, v0}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    invoke-virtual {v7}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    move-result-object v7

    .line 145
    new-instance v8, Landroid/graphics/Typeface$CustomFallbackBuilder;

    invoke-direct {v8, v7}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 146
    invoke-virtual {v0}, Landroid/graphics/fonts/Font;->getStyle()Landroid/graphics/fonts/FontStyle;

    move-result-object v0

    invoke-virtual {v8, v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    move-result-object v0

    .line 147
    invoke-virtual {v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    move-result-object v9
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_3

    goto :goto_1c

    :catch_3
    move-exception v0

    .line 148
    :try_start_11
    const-string v7, "Font load failed"

    const-string v8, "TypefaceCompatApi29Impl"

    .line 149
    invoke-static {v8, v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v9, 0x0

    :goto_1c
    if-eqz v9, :cond_34

    .line 150
    invoke-static {v1, v3, v6, v2, v4}, Luo;->a(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Luo;->a:Lpz;

    .line 151
    invoke-virtual {v1, v0, v9}, Lpz;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_34
    if-eqz v5, :cond_36

    if-eqz v9, :cond_35

    .line 152
    invoke-virtual {v5, v9}, Lui;->d(Landroid/graphics/Typeface;)V

    goto :goto_1d

    :cond_35
    const/4 v1, -0x3

    .line 153
    invoke-virtual {v5, v1}, Lui;->c(I)V
    :try_end_11
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_11 .. :try_end_11} :catch_5
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_4

    :cond_36
    :goto_1d
    return-object v9

    :catch_4
    move-exception v0

    .line 154
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to read xml resource "

    const-string v3, "ResourcesCompat"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 155
    invoke-static {v3, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1e

    :catch_5
    move-exception v0

    .line 156
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Failed to parse xml resource "

    const-string v3, "ResourcesCompat"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 157
    invoke-static {v3, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1e
    if-eqz v5, :cond_37

    const/4 v1, -0x3

    .line 158
    invoke-virtual {v5, v1}, Lui;->c(I)V

    :cond_37
    const/4 v1, 0x0

    return-object v1

    .line 159
    :cond_38
    new-instance v0, Landroid/content/res/Resources$NotFoundException;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Resource \""

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" ("

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ") is not a Font: "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
