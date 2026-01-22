.class public final Ldkp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# static fields
.field private static final k:Llph;


# instance fields
.field public final a:Ldkf;

.field public final b:Ldkk;

.field public final c:Ldld;

.field public final d:Ldlt;

.field public final e:Ljava/lang/Runnable;

.field public final f:Lmar;

.field public g:Z

.field public final h:Lcji;

.field public i:Z

.field public final j:Ldig;

.field private final l:Lcnt;

.field private final m:Ldko;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldkp;->k:Llph;

    .line 4
    .line 5
    return-void
    .line 6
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

.method public constructor <init>(Landroid/content/Context;Ldig;Ldkf;Ldkk;Lmar;Lcji;Lcnt;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ldkp;->i:Z

    .line 6
    .line 7
    new-instance v0, Ldko;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Ldko;-><init>(Ldkp;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Ldkp;->m:Ldko;

    .line 13
    .line 14
    iput-object p2, p0, Ldkp;->j:Ldig;

    .line 15
    .line 16
    iput-object p3, p0, Ldkp;->a:Ldkf;

    .line 17
    .line 18
    iput-object p4, p0, Ldkp;->b:Ldkk;

    .line 19
    .line 20
    new-instance p2, Ldld;

    .line 21
    .line 22
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p2, v0, p3}, Ldld;-><init>(Landroid/view/ViewConfiguration;Ldkf;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Ldkp;->c:Ldld;

    .line 30
    .line 31
    new-instance p2, Ldlt;

    .line 32
    .line 33
    invoke-direct {p2, p1}, Ldlt;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    iput-object p2, p0, Ldkp;->d:Ldlt;

    .line 37
    .line 38
    iput-object p5, p0, Ldkp;->f:Lmar;

    .line 39
    .line 40
    invoke-static {p4}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    new-instance p1, Ldkm;

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    invoke-direct {p1, p4, p2}, Ldkm;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Ldkp;->e:Ljava/lang/Runnable;

    .line 50
    .line 51
    iput-object p6, p0, Ldkp;->h:Lcji;

    .line 52
    .line 53
    iput-object p7, p0, Ldkp;->l:Lcnt;

    .line 54
    .line 55
    return-void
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


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Ldkp;->j:Ldig;

    .line 2
    .line 3
    iget-object v1, v0, Ldig;->a:Ldjx;

    .line 4
    .line 5
    iget v2, v1, Ldjx;->a:F

    .line 6
    .line 7
    const/high16 v3, 0x3f800000    # 1.0f

    .line 8
    .line 9
    invoke-virtual {v1, v2, v3}, Ldjx;->a(FF)V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Ldig;->d:Ldit;

    .line 13
    .line 14
    iget-object v1, v1, Ldit;->p:Landroid/view/ViewGroup;

    .line 15
    .line 16
    iget v2, v0, Ldig;->c:F

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->setElevation(F)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Ldig;->d:Ldit;

    .line 22
    .line 23
    iget-object v1, v1, Ldit;->g:Ldki;

    .line 24
    .line 25
    invoke-interface {v1}, Ldki;->o()V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Ldig;->d:Ldit;

    .line 29
    .line 30
    iget-object v1, v1, Ldit;->g:Ldki;

    .line 31
    .line 32
    invoke-interface {v1}, Ldki;->y()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object v0, v0, Ldig;->d:Ldit;

    .line 39
    .line 40
    iget-object v0, v0, Ldit;->y:Ldiv;

    .line 41
    .line 42
    invoke-virtual {v0}, Ldiv;->d()V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-boolean v0, p0, Ldkp;->i:Z

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, Ldkp;->a:Ldkf;

    .line 50
    .line 51
    iget-object v1, v0, Ldkf;->e:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    iget-object v0, v0, Ldkf;->e:Landroid/view/View;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    int-to-float v0, v0

    .line 64
    const/high16 v2, 0x40800000    # 4.0f

    .line 65
    .line 66
    div-float/2addr v0, v2

    .line 67
    cmpl-float v0, v1, v0

    .line 68
    .line 69
    if-gez v0, :cond_1

    .line 70
    .line 71
    iget-object v0, p0, Ldkp;->a:Ldkf;

    .line 72
    .line 73
    iget-object v0, v0, Ldkf;->e:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v1, 0x0

    .line 80
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object v0, p0, Ldkp;->a:Ldkf;

    .line 89
    .line 90
    iget-object v1, p0, Ldkp;->j:Ldig;

    .line 91
    .line 92
    invoke-static {v1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    new-instance v2, Ldkm;

    .line 96
    .line 97
    const/4 v3, 0x0

    .line 98
    invoke-direct {v2, v1, v3}, Ldkm;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v0, Ldkf;->e:Landroid/view/View;

    .line 102
    .line 103
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    iget-object v3, v0, Ldkf;->e:Landroid/view/View;

    .line 108
    .line 109
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    int-to-float v3, v3

    .line 114
    invoke-virtual {v1, v3}, Landroid/view/ViewPropertyAnimator;->translationYBy(F)Landroid/view/ViewPropertyAnimator;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-wide/16 v3, 0xc8

    .line 119
    .line 120
    invoke-virtual {v1, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    new-instance v3, Ldke;

    .line 125
    .line 126
    invoke-direct {v3, v0, v2}, Ldke;-><init>(Ldkf;Ljava/lang/Runnable;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v3}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 134
    .line 135
    .line 136
    iget-object p0, p0, Ldkp;->l:Lcnt;

    .line 137
    .line 138
    const/4 v0, 0x3

    .line 139
    invoke-interface {p0, v0}, Lcnt;->h(I)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_2
    :goto_0
    iget-object p0, p0, Ldkp;->j:Ldig;

    .line 144
    .line 145
    iget-object v0, p0, Ldig;->d:Ldit;

    .line 146
    .line 147
    iget-object v0, v0, Ldit;->n:Landroid/view/ViewGroup;

    .line 148
    .line 149
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Landroid/view/WindowManager$LayoutParams;

    .line 154
    .line 155
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 156
    .line 157
    iget-object v1, p0, Ldig;->d:Ldit;

    .line 158
    .line 159
    iget-object v1, v1, Ldit;->n:Landroid/view/ViewGroup;

    .line 160
    .line 161
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Landroid/view/WindowManager$LayoutParams;

    .line 166
    .line 167
    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 168
    .line 169
    iget-object v2, p0, Ldig;->d:Ldit;

    .line 170
    .line 171
    invoke-virtual {v2}, Ldmc;->am()Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_3

    .line 176
    .line 177
    iget-object v2, p0, Ldig;->d:Ldit;

    .line 178
    .line 179
    iget-object v2, v2, Ldit;->e:Ldkd;

    .line 180
    .line 181
    iget-object v3, v2, Ldkd;->r:Lcpf;

    .line 182
    .line 183
    iget-object v3, v3, Lcpf;->a:Ljava/util/HashMap;

    .line 184
    .line 185
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    const-string v4, "xPositionLandscape"

    .line 190
    .line 191
    invoke-virtual {v3, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    iget-object v2, v2, Ldkd;->l:Labl;

    .line 195
    .line 196
    invoke-virtual {v2, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    iget-object p0, p0, Ldig;->d:Ldit;

    .line 200
    .line 201
    iget-object p0, p0, Ldit;->e:Ldkd;

    .line 202
    .line 203
    iget-object v0, p0, Ldkd;->r:Lcpf;

    .line 204
    .line 205
    iget-object v0, v0, Lcpf;->a:Ljava/util/HashMap;

    .line 206
    .line 207
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const-string v2, "yPositionLandscape"

    .line 212
    .line 213
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    iget-object p0, p0, Ldkd;->n:Labl;

    .line 217
    .line 218
    invoke-virtual {p0, v1}, Labl;->i(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_3
    iget-object v2, p0, Ldig;->d:Ldit;

    .line 223
    .line 224
    iget-object v2, v2, Ldit;->e:Ldkd;

    .line 225
    .line 226
    iget-object v3, v2, Ldkd;->r:Lcpf;

    .line 227
    .line 228
    iget-object v3, v3, Lcpf;->a:Ljava/util/HashMap;

    .line 229
    .line 230
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    const-string v4, "xPositionPortrait"

    .line 235
    .line 236
    invoke-virtual {v3, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    iget-object v2, v2, Ldkd;->k:Labl;

    .line 240
    .line 241
    invoke-virtual {v2, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    iget-object p0, p0, Ldig;->d:Ldit;

    .line 245
    .line 246
    iget-object p0, p0, Ldit;->e:Ldkd;

    .line 247
    .line 248
    iget-object v0, p0, Ldkd;->r:Lcpf;

    .line 249
    .line 250
    iget-object v0, v0, Lcpf;->a:Ljava/util/HashMap;

    .line 251
    .line 252
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    const-string v2, "yPositionPortrait"

    .line 257
    .line 258
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    iget-object p0, p0, Ldkd;->m:Labl;

    .line 262
    .line 263
    invoke-virtual {p0, v1}, Labl;->i(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    return-void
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
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Ldkp;->c:Ldld;

    .line 6
    .line 7
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x3

    .line 12
    const-wide/16 v5, 0x0

    .line 13
    .line 14
    const/4 v7, 0x2

    .line 15
    const/4 v8, 0x1

    .line 16
    const/4 v9, 0x0

    .line 17
    if-eqz v3, :cond_e

    .line 18
    .line 19
    const-string v10, "onTouchEvent"

    .line 20
    .line 21
    const-string v11, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsTouchState"

    .line 22
    .line 23
    const-string v12, "CaptionsTouchState.java"

    .line 24
    .line 25
    const/4 v13, -0x1

    .line 26
    if-eq v3, v8, :cond_6

    .line 27
    .line 28
    if-eq v3, v7, :cond_2

    .line 29
    .line 30
    if-eq v3, v4, :cond_d

    .line 31
    .line 32
    const/4 v10, 0x6

    .line 33
    if-eq v3, v10, :cond_0

    .line 34
    .line 35
    goto/16 :goto_7

    .line 36
    .line 37
    :cond_0
    iget-boolean v3, v2, Ldld;->n:Z

    .line 38
    .line 39
    if-eqz v3, :cond_11

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ldld;->a(Landroid/view/MotionEvent;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    iget v11, v2, Ldld;->t:I

    .line 53
    .line 54
    if-ne v10, v11, :cond_11

    .line 55
    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    move v3, v8

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move v3, v9

    .line 61
    :goto_0
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    iput v3, v2, Ldld;->t:I

    .line 66
    .line 67
    iget-object v2, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 68
    .line 69
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    invoke-virtual {v2, v3, v10}, Landroid/graphics/PointF;->set(FF)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_7

    .line 81
    .line 82
    :cond_2
    iget-boolean v3, v2, Ldld;->n:Z

    .line 83
    .line 84
    if-eqz v3, :cond_11

    .line 85
    .line 86
    invoke-virtual {v2, v1}, Ldld;->a(Landroid/view/MotionEvent;)V

    .line 87
    .line 88
    .line 89
    iget v3, v2, Ldld;->t:I

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-ne v3, v13, :cond_3

    .line 96
    .line 97
    sget-object v3, Ldld;->a:Llph;

    .line 98
    .line 99
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    check-cast v3, Llpe;

    .line 104
    .line 105
    const/16 v13, 0x60

    .line 106
    .line 107
    invoke-interface {v3, v11, v10, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Llpe;

    .line 112
    .line 113
    iget v2, v2, Ldld;->t:I

    .line 114
    .line 115
    const-string v10, "Invalid active pointer id on MOVE: %d"

    .line 116
    .line 117
    invoke-interface {v3, v10, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_7

    .line 121
    .line 122
    :cond_3
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    iget-object v11, v2, Ldld;->k:Landroid/graphics/PointF;

    .line 131
    .line 132
    iget-object v12, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 133
    .line 134
    iget v12, v12, Landroid/graphics/PointF;->x:F

    .line 135
    .line 136
    sub-float v12, v3, v12

    .line 137
    .line 138
    iget-object v13, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 139
    .line 140
    iget v13, v13, Landroid/graphics/PointF;->y:F

    .line 141
    .line 142
    sub-float v13, v10, v13

    .line 143
    .line 144
    invoke-virtual {v11, v12, v13}, Landroid/graphics/PointF;->set(FF)V

    .line 145
    .line 146
    .line 147
    iget-object v11, v2, Ldld;->i:Landroid/graphics/PointF;

    .line 148
    .line 149
    iget-object v12, v2, Ldld;->h:Landroid/graphics/PointF;

    .line 150
    .line 151
    iget v12, v12, Landroid/graphics/PointF;->x:F

    .line 152
    .line 153
    sub-float v12, v3, v12

    .line 154
    .line 155
    iget-object v13, v2, Ldld;->h:Landroid/graphics/PointF;

    .line 156
    .line 157
    iget v13, v13, Landroid/graphics/PointF;->y:F

    .line 158
    .line 159
    sub-float v13, v10, v13

    .line 160
    .line 161
    invoke-virtual {v11, v12, v13}, Landroid/graphics/PointF;->set(FF)V

    .line 162
    .line 163
    .line 164
    iget-object v11, v2, Ldld;->i:Landroid/graphics/PointF;

    .line 165
    .line 166
    invoke-virtual {v11}, Landroid/graphics/PointF;->length()F

    .line 167
    .line 168
    .line 169
    move-result v11

    .line 170
    iget-object v12, v2, Ldld;->b:Landroid/view/ViewConfiguration;

    .line 171
    .line 172
    invoke-virtual {v12}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 173
    .line 174
    .line 175
    move-result v12

    .line 176
    int-to-float v12, v12

    .line 177
    iget-boolean v13, v2, Ldld;->q:Z

    .line 178
    .line 179
    if-nez v13, :cond_5

    .line 180
    .line 181
    iget-boolean v13, v2, Ldld;->p:Z

    .line 182
    .line 183
    if-nez v13, :cond_4

    .line 184
    .line 185
    cmpl-float v11, v11, v12

    .line 186
    .line 187
    if-lez v11, :cond_5

    .line 188
    .line 189
    iput-boolean v8, v2, Ldld;->p:Z

    .line 190
    .line 191
    iput-boolean v8, v2, Ldld;->s:Z

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_4
    iput-boolean v9, v2, Ldld;->s:Z

    .line 195
    .line 196
    :cond_5
    :goto_1
    iget-object v2, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 197
    .line 198
    invoke-virtual {v2, v3, v10}, Landroid/graphics/PointF;->set(FF)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_7

    .line 202
    .line 203
    :cond_6
    iget-boolean v3, v2, Ldld;->n:Z

    .line 204
    .line 205
    if-eqz v3, :cond_11

    .line 206
    .line 207
    invoke-virtual {v2, v1}, Ldld;->a(Landroid/view/MotionEvent;)V

    .line 208
    .line 209
    .line 210
    iget-object v3, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 211
    .line 212
    if-eqz v3, :cond_7

    .line 213
    .line 214
    iget-object v14, v2, Ldld;->b:Landroid/view/ViewConfiguration;

    .line 215
    .line 216
    invoke-virtual {v14}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 217
    .line 218
    .line 219
    move-result v14

    .line 220
    int-to-float v14, v14

    .line 221
    const/16 v15, 0x3e8

    .line 222
    .line 223
    invoke-virtual {v3, v15, v14}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 224
    .line 225
    .line 226
    iget-object v3, v2, Ldld;->l:Landroid/graphics/PointF;

    .line 227
    .line 228
    iget-object v14, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 229
    .line 230
    invoke-virtual {v14}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 231
    .line 232
    .line 233
    move-result v14

    .line 234
    iget-object v15, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 235
    .line 236
    invoke-virtual {v15}, Landroid/view/VelocityTracker;->getYVelocity()F

    .line 237
    .line 238
    .line 239
    move-result v15

    .line 240
    invoke-virtual {v3, v14, v15}, Landroid/graphics/PointF;->set(FF)V

    .line 241
    .line 242
    .line 243
    :cond_7
    iget v3, v2, Ldld;->t:I

    .line 244
    .line 245
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-ne v3, v13, :cond_8

    .line 250
    .line 251
    sget-object v3, Ldld;->a:Llph;

    .line 252
    .line 253
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    check-cast v3, Llpe;

    .line 258
    .line 259
    const/16 v13, 0x9a

    .line 260
    .line 261
    invoke-interface {v3, v11, v10, v13, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    check-cast v3, Llpe;

    .line 266
    .line 267
    iget v2, v2, Ldld;->t:I

    .line 268
    .line 269
    const-string v10, "Invalid active pointer id on UP: %d"

    .line 270
    .line 271
    invoke-interface {v3, v10, v2}, Llpe;->t(Ljava/lang/String;I)V

    .line 272
    .line 273
    .line 274
    goto/16 :goto_7

    .line 275
    .line 276
    :cond_8
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 277
    .line 278
    .line 279
    move-result-wide v10

    .line 280
    iput-wide v10, v2, Ldld;->g:J

    .line 281
    .line 282
    iget-object v3, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 283
    .line 284
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 285
    .line 286
    .line 287
    move-result v10

    .line 288
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 289
    .line 290
    .line 291
    move-result v11

    .line 292
    invoke-virtual {v3, v10, v11}, Landroid/graphics/PointF;->set(FF)V

    .line 293
    .line 294
    .line 295
    iget-boolean v3, v2, Ldld;->p:Z

    .line 296
    .line 297
    if-nez v3, :cond_a

    .line 298
    .line 299
    iget-boolean v3, v2, Ldld;->q:Z

    .line 300
    .line 301
    if-eqz v3, :cond_9

    .line 302
    .line 303
    goto :goto_2

    .line 304
    :cond_9
    move v3, v9

    .line 305
    goto :goto_3

    .line 306
    :cond_a
    :goto_2
    move v3, v8

    .line 307
    :goto_3
    iput-boolean v3, v2, Ldld;->r:Z

    .line 308
    .line 309
    if-nez v3, :cond_b

    .line 310
    .line 311
    iget-wide v10, v2, Ldld;->f:J

    .line 312
    .line 313
    cmp-long v3, v10, v5

    .line 314
    .line 315
    if-lez v3, :cond_b

    .line 316
    .line 317
    iget-wide v12, v2, Ldld;->g:J

    .line 318
    .line 319
    sub-long/2addr v12, v10

    .line 320
    invoke-static {}, Landroid/view/ViewConfiguration;->getDoubleTapTimeout()I

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    int-to-long v10, v3

    .line 325
    cmp-long v3, v12, v10

    .line 326
    .line 327
    if-gez v3, :cond_b

    .line 328
    .line 329
    move v3, v8

    .line 330
    goto :goto_4

    .line 331
    :cond_b
    move v3, v9

    .line 332
    :goto_4
    iput-boolean v3, v2, Ldld;->o:Z

    .line 333
    .line 334
    if-nez v3, :cond_c

    .line 335
    .line 336
    iget-boolean v3, v2, Ldld;->p:Z

    .line 337
    .line 338
    if-nez v3, :cond_c

    .line 339
    .line 340
    iget-boolean v3, v2, Ldld;->q:Z

    .line 341
    .line 342
    if-nez v3, :cond_c

    .line 343
    .line 344
    invoke-static {}, Landroid/view/ViewConfiguration;->getDoubleTapTimeout()I

    .line 345
    .line 346
    .line 347
    :cond_c
    iget-wide v10, v2, Ldld;->g:J

    .line 348
    .line 349
    iput-wide v10, v2, Ldld;->f:J

    .line 350
    .line 351
    :cond_d
    iget-object v3, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 352
    .line 353
    if-eqz v3, :cond_11

    .line 354
    .line 355
    invoke-virtual {v3}, Landroid/view/VelocityTracker;->recycle()V

    .line 356
    .line 357
    .line 358
    const/4 v3, 0x0

    .line 359
    iput-object v3, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 360
    .line 361
    goto/16 :goto_7

    .line 362
    .line 363
    :cond_e
    iget-boolean v3, v2, Ldld;->m:Z

    .line 364
    .line 365
    iget-object v3, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 366
    .line 367
    if-nez v3, :cond_f

    .line 368
    .line 369
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    iput-object v3, v2, Ldld;->d:Landroid/view/VelocityTracker;

    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_f
    invoke-virtual {v3}, Landroid/view/VelocityTracker;->clear()V

    .line 377
    .line 378
    .line 379
    :goto_5
    invoke-virtual {v2, v1}, Ldld;->a(Landroid/view/MotionEvent;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v1, v9}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 383
    .line 384
    .line 385
    move-result v3

    .line 386
    iput v3, v2, Ldld;->t:I

    .line 387
    .line 388
    iget-object v3, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 389
    .line 390
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 391
    .line 392
    .line 393
    move-result v10

    .line 394
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 395
    .line 396
    .line 397
    move-result v11

    .line 398
    invoke-virtual {v3, v10, v11}, Landroid/graphics/PointF;->set(FF)V

    .line 399
    .line 400
    .line 401
    iget-object v3, v2, Ldld;->h:Landroid/graphics/PointF;

    .line 402
    .line 403
    iget-object v10, v2, Ldld;->j:Landroid/graphics/PointF;

    .line 404
    .line 405
    invoke-virtual {v3, v10}, Landroid/graphics/PointF;->set(Landroid/graphics/PointF;)V

    .line 406
    .line 407
    .line 408
    iput-boolean v8, v2, Ldld;->n:Z

    .line 409
    .line 410
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 411
    .line 412
    .line 413
    move-result-wide v10

    .line 414
    iput-wide v10, v2, Ldld;->e:J

    .line 415
    .line 416
    iget-object v3, v2, Ldld;->c:Ldkf;

    .line 417
    .line 418
    iget-object v10, v2, Ldld;->h:Landroid/graphics/PointF;

    .line 419
    .line 420
    iget-object v11, v3, Ldkf;->f:Lj$/util/Optional;

    .line 421
    .line 422
    invoke-virtual {v11}, Lj$/util/Optional;->isPresent()Z

    .line 423
    .line 424
    .line 425
    move-result v11

    .line 426
    if-eqz v11, :cond_10

    .line 427
    .line 428
    iget-object v11, v3, Ldkf;->f:Lj$/util/Optional;

    .line 429
    .line 430
    invoke-virtual {v11}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v11

    .line 434
    check-cast v11, Landroid/view/View;

    .line 435
    .line 436
    iget v3, v3, Ldkf;->g:I

    .line 437
    .line 438
    invoke-static {v11}, Lws;->q(Landroid/view/View;)Landroid/graphics/Rect;

    .line 439
    .line 440
    .line 441
    move-result-object v12

    .line 442
    div-int/2addr v3, v7

    .line 443
    iget v13, v12, Landroid/graphics/Rect;->top:I

    .line 444
    .line 445
    sub-int/2addr v13, v3

    .line 446
    iput v13, v12, Landroid/graphics/Rect;->top:I

    .line 447
    .line 448
    iget v13, v12, Landroid/graphics/Rect;->bottom:I

    .line 449
    .line 450
    add-int/2addr v13, v3

    .line 451
    iput v13, v12, Landroid/graphics/Rect;->bottom:I

    .line 452
    .line 453
    invoke-virtual {v11}, Landroid/view/View;->getVisibility()I

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-nez v3, :cond_10

    .line 458
    .line 459
    iget v3, v10, Landroid/graphics/PointF;->x:F

    .line 460
    .line 461
    float-to-int v3, v3

    .line 462
    iget v10, v10, Landroid/graphics/PointF;->y:F

    .line 463
    .line 464
    float-to-int v10, v10

    .line 465
    invoke-virtual {v12, v3, v10}, Landroid/graphics/Rect;->contains(II)Z

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    if-eqz v3, :cond_10

    .line 470
    .line 471
    move v3, v8

    .line 472
    goto :goto_6

    .line 473
    :cond_10
    move v3, v9

    .line 474
    :goto_6
    iput-boolean v3, v2, Ldld;->q:Z

    .line 475
    .line 476
    :cond_11
    :goto_7
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getAction()I

    .line 477
    .line 478
    .line 479
    move-result v2

    .line 480
    const-wide/16 v10, 0xe1

    .line 481
    .line 482
    if-eqz v2, :cond_2b

    .line 483
    .line 484
    const/high16 v3, 0x3f800000    # 1.0f

    .line 485
    .line 486
    if-eq v2, v8, :cond_1d

    .line 487
    .line 488
    if-eq v2, v7, :cond_12

    .line 489
    .line 490
    if-eq v2, v4, :cond_2a

    .line 491
    .line 492
    sget-object v2, Ldkp;->k:Llph;

    .line 493
    .line 494
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    check-cast v2, Llpe;

    .line 499
    .line 500
    const-string v3, "onTouch"

    .line 501
    .line 502
    const/16 v4, 0x63

    .line 503
    .line 504
    const-string v5, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsGestureListener"

    .line 505
    .line 506
    const-string v6, "CaptionsGestureListener.java"

    .line 507
    .line 508
    invoke-interface {v2, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    check-cast v2, Llpe;

    .line 513
    .line 514
    invoke-virtual/range {p2 .. p2}, Landroid/view/MotionEvent;->getAction()I

    .line 515
    .line 516
    .line 517
    move-result v1

    .line 518
    const-string v3, "Unexpected action: %d"

    .line 519
    .line 520
    invoke-interface {v2, v3, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 521
    .line 522
    .line 523
    iget-object v0, v0, Ldkp;->c:Ldld;

    .line 524
    .line 525
    invoke-virtual {v0}, Ldld;->b()V

    .line 526
    .line 527
    .line 528
    return v9

    .line 529
    :cond_12
    iget-object v1, v0, Ldkp;->c:Ldld;

    .line 530
    .line 531
    iget-boolean v1, v1, Ldld;->s:Z

    .line 532
    .line 533
    if-eqz v1, :cond_13

    .line 534
    .line 535
    iget-object v1, v0, Ldkp;->j:Ldig;

    .line 536
    .line 537
    iget-object v2, v1, Ldig;->a:Ldjx;

    .line 538
    .line 539
    iget v4, v2, Ldjx;->a:F

    .line 540
    .line 541
    invoke-virtual {v2, v3, v4}, Ldjx;->a(FF)V

    .line 542
    .line 543
    .line 544
    iget-object v2, v1, Ldig;->d:Ldit;

    .line 545
    .line 546
    iget-object v2, v2, Ldit;->p:Landroid/view/ViewGroup;

    .line 547
    .line 548
    iget v3, v1, Ldig;->b:F

    .line 549
    .line 550
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->setElevation(F)V

    .line 551
    .line 552
    .line 553
    iget-object v1, v1, Ldig;->d:Ldit;

    .line 554
    .line 555
    iget-object v1, v1, Ldit;->g:Ldki;

    .line 556
    .line 557
    invoke-interface {v1}, Ldki;->k()V

    .line 558
    .line 559
    .line 560
    :cond_13
    iget-object v1, v0, Ldkp;->m:Ldko;

    .line 561
    .line 562
    iget-object v0, v0, Ldkp;->c:Ldld;

    .line 563
    .line 564
    iget-boolean v2, v0, Ldld;->n:Z

    .line 565
    .line 566
    if-eqz v2, :cond_31

    .line 567
    .line 568
    iget-boolean v2, v0, Ldld;->s:Z

    .line 569
    .line 570
    if-eqz v2, :cond_15

    .line 571
    .line 572
    iget-object v2, v1, Ldko;->a:Lmap;

    .line 573
    .line 574
    if-eqz v2, :cond_14

    .line 575
    .line 576
    invoke-interface {v2, v9}, Lmap;->cancel(Z)Z

    .line 577
    .line 578
    .line 579
    :cond_14
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 580
    .line 581
    iget-object v2, v2, Ldkp;->b:Ldkk;

    .line 582
    .line 583
    invoke-virtual {v2}, Ldkk;->a()V

    .line 584
    .line 585
    .line 586
    :cond_15
    iget-object v2, v0, Ldld;->i:Landroid/graphics/PointF;

    .line 587
    .line 588
    iget v3, v2, Landroid/graphics/PointF;->x:F

    .line 589
    .line 590
    float-to-int v3, v3

    .line 591
    iget v2, v2, Landroid/graphics/PointF;->y:F

    .line 592
    .line 593
    float-to-int v2, v2

    .line 594
    iget-boolean v4, v0, Ldld;->q:Z

    .line 595
    .line 596
    if-eqz v4, :cond_16

    .line 597
    .line 598
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 599
    .line 600
    iget-object v0, v0, Ldkp;->j:Ldig;

    .line 601
    .line 602
    invoke-virtual {v0, v2}, Ldig;->a(I)V

    .line 603
    .line 604
    .line 605
    goto/16 :goto_11

    .line 606
    .line 607
    :cond_16
    iget-boolean v0, v0, Ldld;->p:Z

    .line 608
    .line 609
    if-eqz v0, :cond_31

    .line 610
    .line 611
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 612
    .line 613
    iget-object v0, v0, Ldkp;->a:Ldkf;

    .line 614
    .line 615
    invoke-virtual {v0}, Ldkf;->c()I

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    iput v0, v1, Ldko;->e:I

    .line 620
    .line 621
    iget v4, v1, Ldko;->d:I

    .line 622
    .line 623
    sub-int/2addr v0, v4

    .line 624
    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    iput v0, v1, Ldko;->f:I

    .line 629
    .line 630
    if-lt v2, v0, :cond_17

    .line 631
    .line 632
    move v0, v8

    .line 633
    goto :goto_8

    .line 634
    :cond_17
    move v0, v9

    .line 635
    :goto_8
    iget-object v4, v1, Ldko;->g:Ldkp;

    .line 636
    .line 637
    iget-boolean v5, v4, Ldkp;->g:Z

    .line 638
    .line 639
    if-eqz v5, :cond_18

    .line 640
    .line 641
    iput-boolean v0, v4, Ldkp;->g:Z

    .line 642
    .line 643
    :cond_18
    if-eqz v0, :cond_19

    .line 644
    .line 645
    iget-boolean v5, v4, Ldkp;->i:Z

    .line 646
    .line 647
    if-nez v5, :cond_19

    .line 648
    .line 649
    iput-boolean v8, v4, Ldkp;->i:Z

    .line 650
    .line 651
    :cond_19
    iget-object v4, v4, Ldkp;->h:Lcji;

    .line 652
    .line 653
    invoke-interface {v4}, Lcji;->H()Z

    .line 654
    .line 655
    .line 656
    move-result v4

    .line 657
    if-eqz v4, :cond_1b

    .line 658
    .line 659
    iget-object v4, v1, Ldko;->g:Ldkp;

    .line 660
    .line 661
    iget-object v4, v4, Ldkp;->a:Ldkf;

    .line 662
    .line 663
    iget v5, v1, Ldko;->c:I

    .line 664
    .line 665
    add-int/2addr v5, v3

    .line 666
    iget-object v3, v4, Ldkf;->c:Landroid/view/View;

    .line 667
    .line 668
    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    .line 669
    .line 670
    .line 671
    move-result v3

    .line 672
    if-nez v3, :cond_1a

    .line 673
    .line 674
    sget-object v3, Ldkf;->a:Llph;

    .line 675
    .line 676
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    check-cast v3, Llpe;

    .line 681
    .line 682
    const-string v4, "setXPosition"

    .line 683
    .line 684
    const/16 v5, 0x46

    .line 685
    .line 686
    const-string v6, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewPositionManager"

    .line 687
    .line 688
    const-string v7, "CaptionViewPositionManager.java"

    .line 689
    .line 690
    invoke-interface {v3, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    check-cast v3, Llpe;

    .line 695
    .line 696
    const-string v4, "Tried to set X position of a detached view, ignoring"

    .line 697
    .line 698
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    goto :goto_9

    .line 702
    :cond_1a
    iget-object v3, v4, Ldkf;->c:Landroid/view/View;

    .line 703
    .line 704
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 705
    .line 706
    .line 707
    move-result-object v3

    .line 708
    check-cast v3, Landroid/view/WindowManager$LayoutParams;

    .line 709
    .line 710
    invoke-virtual {v4}, Ldkf;->b()I

    .line 711
    .line 712
    .line 713
    move-result v6

    .line 714
    invoke-static {v5, v6}, Ldkf;->i(II)I

    .line 715
    .line 716
    .line 717
    move-result v5

    .line 718
    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 719
    .line 720
    iget-object v5, v4, Ldkf;->d:Landroid/view/WindowManager;

    .line 721
    .line 722
    iget-object v4, v4, Ldkf;->c:Landroid/view/View;

    .line 723
    .line 724
    invoke-interface {v5, v4, v3}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 725
    .line 726
    .line 727
    :cond_1b
    :goto_9
    if-eqz v0, :cond_1c

    .line 728
    .line 729
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 730
    .line 731
    iget-object v0, v0, Ldkp;->a:Ldkf;

    .line 732
    .line 733
    iget v3, v1, Ldko;->e:I

    .line 734
    .line 735
    invoke-virtual {v0, v3}, Ldkf;->h(I)V

    .line 736
    .line 737
    .line 738
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 739
    .line 740
    iget-object v0, v0, Ldkp;->a:Ldkf;

    .line 741
    .line 742
    iget v1, v1, Ldko;->f:I

    .line 743
    .line 744
    sub-int/2addr v2, v1

    .line 745
    invoke-virtual {v0, v2}, Ldkf;->g(I)V

    .line 746
    .line 747
    .line 748
    goto/16 :goto_11

    .line 749
    .line 750
    :cond_1c
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 751
    .line 752
    iget-object v0, v0, Ldkp;->a:Ldkf;

    .line 753
    .line 754
    iget v3, v1, Ldko;->d:I

    .line 755
    .line 756
    add-int/2addr v3, v2

    .line 757
    invoke-virtual {v0, v3}, Ldkf;->h(I)V

    .line 758
    .line 759
    .line 760
    iget-object v0, v1, Ldko;->g:Ldkp;

    .line 761
    .line 762
    iget-object v0, v0, Ldkp;->a:Ldkf;

    .line 763
    .line 764
    invoke-virtual {v0, v9}, Ldkf;->g(I)V

    .line 765
    .line 766
    .line 767
    goto/16 :goto_11

    .line 768
    .line 769
    :cond_1d
    iget-object v1, v0, Ldkp;->c:Ldld;

    .line 770
    .line 771
    iget-boolean v1, v1, Ldld;->p:Z

    .line 772
    .line 773
    if-nez v1, :cond_1e

    .line 774
    .line 775
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->performClick()Z

    .line 776
    .line 777
    .line 778
    :cond_1e
    iget-object v1, v0, Ldkp;->m:Ldko;

    .line 779
    .line 780
    iget-object v2, v0, Ldkp;->c:Ldld;

    .line 781
    .line 782
    iget-object v4, v1, Ldko;->g:Ldkp;

    .line 783
    .line 784
    iget-object v4, v4, Ldkp;->b:Ldkk;

    .line 785
    .line 786
    iget-object v12, v4, Ldkk;->e:Landroid/view/View;

    .line 787
    .line 788
    const/4 v13, 0x0

    .line 789
    if-eqz v12, :cond_1f

    .line 790
    .line 791
    invoke-virtual {v12}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 792
    .line 793
    .line 794
    move-result-object v12

    .line 795
    invoke-virtual {v12, v13}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 796
    .line 797
    .line 798
    move-result-object v12

    .line 799
    sget-object v14, Ldkk;->b:Landroid/view/animation/Interpolator;

    .line 800
    .line 801
    invoke-virtual {v12, v14}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 802
    .line 803
    .line 804
    move-result-object v12

    .line 805
    invoke-virtual {v12, v5, v6}, Landroid/view/ViewPropertyAnimator;->setStartDelay(J)Landroid/view/ViewPropertyAnimator;

    .line 806
    .line 807
    .line 808
    move-result-object v12

    .line 809
    invoke-virtual {v12, v10, v11}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 810
    .line 811
    .line 812
    move-result-object v10

    .line 813
    new-instance v11, Ldkj;

    .line 814
    .line 815
    invoke-direct {v11, v4, v9}, Ldkj;-><init>(Ldkk;I)V

    .line 816
    .line 817
    .line 818
    invoke-virtual {v10, v11}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    .line 819
    .line 820
    .line 821
    move-result-object v4

    .line 822
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 823
    .line 824
    .line 825
    :cond_1f
    iget-boolean v4, v2, Ldld;->n:Z

    .line 826
    .line 827
    if-eqz v4, :cond_2a

    .line 828
    .line 829
    iget-boolean v4, v2, Ldld;->o:Z

    .line 830
    .line 831
    if-eqz v4, :cond_20

    .line 832
    .line 833
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 834
    .line 835
    iget-object v2, v2, Ldkp;->j:Ldig;

    .line 836
    .line 837
    iget-object v2, v2, Ldig;->d:Ldit;

    .line 838
    .line 839
    invoke-virtual {v2}, Ldit;->H()V

    .line 840
    .line 841
    .line 842
    iget-object v1, v1, Ldko;->g:Ldkp;

    .line 843
    .line 844
    invoke-virtual {v1}, Ldkp;->a()V

    .line 845
    .line 846
    .line 847
    goto/16 :goto_f

    .line 848
    .line 849
    :cond_20
    iget-boolean v4, v2, Ldld;->q:Z

    .line 850
    .line 851
    if-nez v4, :cond_21

    .line 852
    .line 853
    iget-boolean v4, v2, Ldld;->p:Z

    .line 854
    .line 855
    if-nez v4, :cond_21

    .line 856
    .line 857
    iget-object v4, v1, Ldko;->g:Ldkp;

    .line 858
    .line 859
    iget-object v10, v4, Ldkp;->c:Ldld;

    .line 860
    .line 861
    iget-wide v11, v10, Ldld;->g:J

    .line 862
    .line 863
    iget-wide v14, v10, Ldld;->e:J

    .line 864
    .line 865
    sub-long/2addr v11, v14

    .line 866
    const-wide/16 v14, 0x1f4

    .line 867
    .line 868
    cmp-long v10, v11, v14

    .line 869
    .line 870
    if-gez v10, :cond_21

    .line 871
    .line 872
    iget-object v2, v4, Ldkp;->f:Lmar;

    .line 873
    .line 874
    new-instance v3, Ldkm;

    .line 875
    .line 876
    invoke-direct {v3, v1, v7}, Ldkm;-><init>(Ljava/lang/Object;I)V

    .line 877
    .line 878
    .line 879
    const-wide/16 v4, 0xc8

    .line 880
    .line 881
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 882
    .line 883
    invoke-interface {v2, v3, v4, v5, v6}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 884
    .line 885
    .line 886
    move-result-object v2

    .line 887
    iput-object v2, v1, Ldko;->b:Lmap;

    .line 888
    .line 889
    goto/16 :goto_f

    .line 890
    .line 891
    :cond_21
    iget-object v4, v2, Ldld;->l:Landroid/graphics/PointF;

    .line 892
    .line 893
    iget v10, v4, Landroid/graphics/PointF;->x:F

    .line 894
    .line 895
    iget v4, v4, Landroid/graphics/PointF;->y:F

    .line 896
    .line 897
    invoke-static {v10, v4}, Landroid/graphics/PointF;->length(FF)F

    .line 898
    .line 899
    .line 900
    move-result v4

    .line 901
    iget-object v10, v2, Ldld;->i:Landroid/graphics/PointF;

    .line 902
    .line 903
    iget v10, v10, Landroid/graphics/PointF;->y:F

    .line 904
    .line 905
    float-to-int v10, v10

    .line 906
    iget-object v11, v1, Ldko;->g:Ldkp;

    .line 907
    .line 908
    iget-boolean v12, v11, Ldkp;->i:Z

    .line 909
    .line 910
    if-nez v12, :cond_22

    .line 911
    .line 912
    iget-object v12, v11, Ldkp;->d:Ldlt;

    .line 913
    .line 914
    iget v12, v12, Ldlt;->b:F

    .line 915
    .line 916
    cmpl-float v12, v4, v12

    .line 917
    .line 918
    if-lez v12, :cond_22

    .line 919
    .line 920
    move v12, v8

    .line 921
    goto :goto_a

    .line 922
    :cond_22
    move v12, v9

    .line 923
    :goto_a
    iget-boolean v14, v2, Ldld;->q:Z

    .line 924
    .line 925
    if-eqz v14, :cond_23

    .line 926
    .line 927
    iget-object v2, v11, Ldkp;->j:Ldig;

    .line 928
    .line 929
    invoke-virtual {v2, v10}, Ldig;->a(I)V

    .line 930
    .line 931
    .line 932
    goto/16 :goto_e

    .line 933
    .line 934
    :cond_23
    iget-boolean v2, v2, Ldld;->p:Z

    .line 935
    .line 936
    if-eqz v2, :cond_29

    .line 937
    .line 938
    if-eqz v12, :cond_29

    .line 939
    .line 940
    iget-object v2, v11, Ldkp;->a:Ldkf;

    .line 941
    .line 942
    invoke-virtual {v2}, Ldkf;->e()I

    .line 943
    .line 944
    .line 945
    move-result v2

    .line 946
    int-to-float v2, v2

    .line 947
    iget-object v12, v1, Ldko;->g:Ldkp;

    .line 948
    .line 949
    iget-object v12, v12, Ldkp;->a:Ldkf;

    .line 950
    .line 951
    invoke-virtual {v12}, Ldkf;->e()I

    .line 952
    .line 953
    .line 954
    move-result v12

    .line 955
    add-int/2addr v12, v10

    .line 956
    sget-object v14, Ldlu;->a:Landroid/view/animation/Interpolator;

    .line 957
    .line 958
    int-to-float v12, v12

    .line 959
    new-array v7, v7, [F

    .line 960
    .line 961
    aput v2, v7, v9

    .line 962
    .line 963
    aput v12, v7, v8

    .line 964
    .line 965
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 966
    .line 967
    .line 968
    move-result-object v2

    .line 969
    invoke-virtual {v2, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 970
    .line 971
    .line 972
    invoke-virtual {v2, v14}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 973
    .line 974
    .line 975
    new-instance v5, Ldkl;

    .line 976
    .line 977
    invoke-direct {v5, v11}, Ldkl;-><init>(Ldkp;)V

    .line 978
    .line 979
    .line 980
    invoke-virtual {v2, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 981
    .line 982
    .line 983
    iget-object v5, v1, Ldko;->g:Ldkp;

    .line 984
    .line 985
    iget-object v5, v5, Ldkp;->d:Ldlt;

    .line 986
    .line 987
    int-to-float v6, v10

    .line 988
    add-float/2addr v6, v13

    .line 989
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 990
    .line 991
    .line 992
    move-result v7

    .line 993
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 994
    .line 995
    .line 996
    move-result v9

    .line 997
    div-float/2addr v9, v7

    .line 998
    float-to-double v9, v9

    .line 999
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 1000
    .line 1001
    .line 1002
    move-result-wide v9

    .line 1003
    const-wide/high16 v11, 0x4004000000000000L    # 2.5

    .line 1004
    .line 1005
    mul-double/2addr v9, v11

    .line 1006
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 1007
    .line 1008
    .line 1009
    move-result v6

    .line 1010
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 1011
    .line 1012
    .line 1013
    move-result v4

    .line 1014
    iget v7, v5, Ldlt;->c:F

    .line 1015
    .line 1016
    div-float v7, v3, v7

    .line 1017
    .line 1018
    const/high16 v11, 0x3f400000    # 0.75f

    .line 1019
    .line 1020
    invoke-static {v11, v7, v3}, Ldlt;->a(FFF)F

    .line 1021
    .line 1022
    .line 1023
    move-result v7

    .line 1024
    mul-float v11, v7, v6

    .line 1025
    .line 1026
    div-float/2addr v11, v4

    .line 1027
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 1028
    .line 1029
    .line 1030
    move-result v12

    .line 1031
    if-eqz v12, :cond_24

    .line 1032
    .line 1033
    sget-object v3, Ldlt;->a:Llph;

    .line 1034
    .line 1035
    invoke-virtual {v3}, Llns;->g()Lloq;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v3

    .line 1039
    check-cast v3, Llpe;

    .line 1040
    .line 1041
    const-string v7, "getInterpolator"

    .line 1042
    .line 1043
    const/16 v12, 0x8b

    .line 1044
    .line 1045
    const-string v13, "com/google/android/apps/miphone/aiai/captions/ui/impl/FlingAnimationUtils"

    .line 1046
    .line 1047
    const-string v14, "FlingAnimationUtils.java"

    .line 1048
    .line 1049
    invoke-interface {v3, v13, v7, v12, v14}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v3

    .line 1053
    check-cast v3, Llpe;

    .line 1054
    .line 1055
    const-string v7, "Invalid velocity factor"

    .line 1056
    .line 1057
    invoke-interface {v3, v7}, Llpe;->s(Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    sget-object v3, Ldlu;->b:Landroid/view/animation/Interpolator;

    .line 1061
    .line 1062
    goto :goto_b

    .line 1063
    :cond_24
    iget v12, v5, Ldlt;->e:F

    .line 1064
    .line 1065
    cmpl-float v12, v7, v12

    .line 1066
    .line 1067
    if-nez v12, :cond_25

    .line 1068
    .line 1069
    iget v12, v5, Ldlt;->f:F

    .line 1070
    .line 1071
    cmpl-float v12, v12, v3

    .line 1072
    .line 1073
    if-eqz v12, :cond_26

    .line 1074
    .line 1075
    :cond_25
    mul-float v12, v7, v13

    .line 1076
    .line 1077
    iget v14, v5, Ldlt;->c:F

    .line 1078
    .line 1079
    :try_start_0
    new-instance v15, Landroid/view/animation/PathInterpolator;

    .line 1080
    .line 1081
    invoke-direct {v15, v13, v12, v14, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 1082
    .line 1083
    .line 1084
    iput-object v15, v5, Ldlt;->d:Landroid/view/animation/PathInterpolator;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1085
    .line 1086
    iput v7, v5, Ldlt;->e:F

    .line 1087
    .line 1088
    iput v3, v5, Ldlt;->f:F

    .line 1089
    .line 1090
    :cond_26
    iget-object v3, v5, Ldlt;->d:Landroid/view/animation/PathInterpolator;

    .line 1091
    .line 1092
    :goto_b
    double-to-float v7, v9

    .line 1093
    cmpg-float v9, v11, v7

    .line 1094
    .line 1095
    if-gtz v9, :cond_27

    .line 1096
    .line 1097
    iget-object v4, v5, Ldlt;->g:Lndp;

    .line 1098
    .line 1099
    iput-object v3, v4, Lndp;->a:Ljava/lang/Object;

    .line 1100
    .line 1101
    goto :goto_d

    .line 1102
    :cond_27
    iget v9, v5, Ldlt;->b:F

    .line 1103
    .line 1104
    cmpl-float v9, v4, v9

    .line 1105
    .line 1106
    if-ltz v9, :cond_28

    .line 1107
    .line 1108
    new-instance v9, Ldls;

    .line 1109
    .line 1110
    invoke-direct {v9, v7, v4, v6}, Ldls;-><init>(FFF)V

    .line 1111
    .line 1112
    .line 1113
    iget-object v4, v5, Ldlt;->g:Lndp;

    .line 1114
    .line 1115
    new-instance v6, Ldlr;

    .line 1116
    .line 1117
    sget-object v10, Ldlu;->b:Landroid/view/animation/Interpolator;

    .line 1118
    .line 1119
    invoke-direct {v6, v9, v3, v10}, Ldlr;-><init>(Landroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;Landroid/view/animation/Interpolator;)V

    .line 1120
    .line 1121
    .line 1122
    iput-object v6, v4, Lndp;->a:Ljava/lang/Object;

    .line 1123
    .line 1124
    goto :goto_c

    .line 1125
    :cond_28
    iget-object v3, v5, Ldlt;->g:Lndp;

    .line 1126
    .line 1127
    sget-object v4, Ldlu;->a:Landroid/view/animation/Interpolator;

    .line 1128
    .line 1129
    iput-object v4, v3, Lndp;->a:Ljava/lang/Object;

    .line 1130
    .line 1131
    :goto_c
    move v11, v7

    .line 1132
    :goto_d
    iget-object v3, v5, Ldlt;->g:Lndp;

    .line 1133
    .line 1134
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 1135
    .line 1136
    mul-float/2addr v11, v4

    .line 1137
    float-to-long v4, v11

    .line 1138
    invoke-virtual {v2, v4, v5}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 1139
    .line 1140
    .line 1141
    iget-object v3, v3, Lndp;->a:Ljava/lang/Object;

    .line 1142
    .line 1143
    invoke-virtual {v2, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 1144
    .line 1145
    .line 1146
    new-instance v3, Ldkn;

    .line 1147
    .line 1148
    invoke-direct {v3, v1}, Ldkn;-><init>(Ldko;)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->start()V

    .line 1155
    .line 1156
    .line 1157
    goto :goto_f

    .line 1158
    :catch_0
    move-exception v0

    .line 1159
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1160
    .line 1161
    new-instance v2, Ljava/lang/StringBuilder;

    .line 1162
    .line 1163
    const-string v3, "Illegal path with x1=0.0 y1="

    .line 1164
    .line 1165
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 1169
    .line 1170
    .line 1171
    const-string v3, " x2="

    .line 1172
    .line 1173
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 1177
    .line 1178
    .line 1179
    const-string v3, " y2=1.0"

    .line 1180
    .line 1181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1182
    .line 1183
    .line 1184
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v2

    .line 1188
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1189
    .line 1190
    .line 1191
    throw v1

    .line 1192
    :cond_29
    :goto_e
    iget-object v1, v1, Ldko;->g:Ldkp;

    .line 1193
    .line 1194
    invoke-virtual {v1}, Ldkp;->a()V

    .line 1195
    .line 1196
    .line 1197
    :cond_2a
    :goto_f
    iget-object v0, v0, Ldkp;->c:Ldld;

    .line 1198
    .line 1199
    invoke-virtual {v0}, Ldld;->b()V

    .line 1200
    .line 1201
    .line 1202
    goto/16 :goto_11

    .line 1203
    .line 1204
    :cond_2b
    iget-object v1, v0, Ldkp;->j:Ldig;

    .line 1205
    .line 1206
    iget-object v2, v1, Ldig;->d:Ldit;

    .line 1207
    .line 1208
    invoke-virtual {v2}, Ldit;->K()V

    .line 1209
    .line 1210
    .line 1211
    iget-object v2, v1, Ldig;->d:Ldit;

    .line 1212
    .line 1213
    invoke-virtual {v2}, Ldit;->I()V

    .line 1214
    .line 1215
    .line 1216
    iget-object v2, v1, Ldig;->d:Ldit;

    .line 1217
    .line 1218
    iget-object v2, v2, Ldit;->g:Ldki;

    .line 1219
    .line 1220
    invoke-interface {v2}, Ldki;->p()V

    .line 1221
    .line 1222
    .line 1223
    iget-object v2, v1, Ldig;->d:Ldit;

    .line 1224
    .line 1225
    iget-object v2, v2, Ldit;->g:Ldki;

    .line 1226
    .line 1227
    invoke-interface {v2}, Ldki;->y()Z

    .line 1228
    .line 1229
    .line 1230
    move-result v2

    .line 1231
    if-eqz v2, :cond_2c

    .line 1232
    .line 1233
    iget-object v1, v1, Ldig;->d:Ldit;

    .line 1234
    .line 1235
    iget-object v1, v1, Ldit;->y:Ldiv;

    .line 1236
    .line 1237
    invoke-virtual {v1}, Ldiv;->c()V

    .line 1238
    .line 1239
    .line 1240
    :cond_2c
    iget-object v1, v0, Ldkp;->m:Ldko;

    .line 1241
    .line 1242
    iget-object v0, v0, Ldkp;->c:Ldld;

    .line 1243
    .line 1244
    iget-boolean v2, v0, Ldld;->n:Z

    .line 1245
    .line 1246
    if-eqz v2, :cond_31

    .line 1247
    .line 1248
    iget-object v2, v1, Ldko;->b:Lmap;

    .line 1249
    .line 1250
    if-eqz v2, :cond_2d

    .line 1251
    .line 1252
    invoke-interface {v2, v9}, Lmap;->cancel(Z)Z

    .line 1253
    .line 1254
    .line 1255
    :cond_2d
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 1256
    .line 1257
    iget-object v2, v2, Ldkp;->a:Ldkf;

    .line 1258
    .line 1259
    invoke-virtual {v2}, Ldkf;->c()I

    .line 1260
    .line 1261
    .line 1262
    move-result v2

    .line 1263
    iput v2, v1, Ldko;->e:I

    .line 1264
    .line 1265
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 1266
    .line 1267
    iget-object v2, v2, Ldkp;->a:Ldkf;

    .line 1268
    .line 1269
    invoke-virtual {v2}, Ldkf;->e()I

    .line 1270
    .line 1271
    .line 1272
    move-result v2

    .line 1273
    iput v2, v1, Ldko;->d:I

    .line 1274
    .line 1275
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 1276
    .line 1277
    iget-object v2, v2, Ldkp;->a:Ldkf;

    .line 1278
    .line 1279
    invoke-virtual {v2}, Ldkf;->d()I

    .line 1280
    .line 1281
    .line 1282
    move-result v2

    .line 1283
    iput v2, v1, Ldko;->c:I

    .line 1284
    .line 1285
    iget v2, v1, Ldko;->e:I

    .line 1286
    .line 1287
    iget v3, v1, Ldko;->d:I

    .line 1288
    .line 1289
    sub-int/2addr v2, v3

    .line 1290
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    .line 1291
    .line 1292
    .line 1293
    move-result v2

    .line 1294
    iput v2, v1, Ldko;->f:I

    .line 1295
    .line 1296
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 1297
    .line 1298
    iget-object v3, v0, Ldld;->h:Landroid/graphics/PointF;

    .line 1299
    .line 1300
    iget v3, v3, Landroid/graphics/PointF;->y:F

    .line 1301
    .line 1302
    iget v4, v1, Ldko;->e:I

    .line 1303
    .line 1304
    int-to-float v4, v4

    .line 1305
    cmpl-float v3, v3, v4

    .line 1306
    .line 1307
    if-ltz v3, :cond_2e

    .line 1308
    .line 1309
    move v3, v8

    .line 1310
    goto :goto_10

    .line 1311
    :cond_2e
    move v3, v9

    .line 1312
    :goto_10
    iput-boolean v3, v2, Ldkp;->g:Z

    .line 1313
    .line 1314
    iget-object v2, v1, Ldko;->g:Ldkp;

    .line 1315
    .line 1316
    iput-boolean v9, v2, Ldkp;->i:Z

    .line 1317
    .line 1318
    iget-boolean v0, v0, Ldld;->q:Z

    .line 1319
    .line 1320
    if-nez v0, :cond_30

    .line 1321
    .line 1322
    iget-boolean v0, v2, Ldkp;->g:Z

    .line 1323
    .line 1324
    if-eqz v0, :cond_2f

    .line 1325
    .line 1326
    iget-object v0, v2, Ldkp;->b:Ldkk;

    .line 1327
    .line 1328
    invoke-virtual {v0}, Ldkk;->a()V

    .line 1329
    .line 1330
    .line 1331
    goto :goto_11

    .line 1332
    :cond_2f
    iget-object v0, v2, Ldkp;->f:Lmar;

    .line 1333
    .line 1334
    iget-object v2, v2, Ldkp;->e:Ljava/lang/Runnable;

    .line 1335
    .line 1336
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1337
    .line 1338
    invoke-interface {v0, v2, v10, v11, v3}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v0

    .line 1342
    iput-object v0, v1, Ldko;->a:Lmap;

    .line 1343
    .line 1344
    goto :goto_11

    .line 1345
    :cond_30
    iget-object v0, v2, Ldkp;->j:Ldig;

    .line 1346
    .line 1347
    iget-object v1, v0, Ldig;->d:Ldit;

    .line 1348
    .line 1349
    invoke-virtual {v1}, Ldit;->r()I

    .line 1350
    .line 1351
    .line 1352
    move-result v2

    .line 1353
    invoke-virtual {v1}, Ldit;->t()I

    .line 1354
    .line 1355
    .line 1356
    move-result v3

    .line 1357
    sub-int/2addr v3, v2

    .line 1358
    iget-object v4, v1, Ldit;->z:Ljzm;

    .line 1359
    .line 1360
    invoke-virtual {v4}, Ljzm;->i()I

    .line 1361
    .line 1362
    .line 1363
    move-result v4

    .line 1364
    iget-object v5, v1, Ldit;->n:Landroid/view/ViewGroup;

    .line 1365
    .line 1366
    invoke-static {v5}, Lws;->q(Landroid/view/View;)Landroid/graphics/Rect;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v5

    .line 1370
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    .line 1371
    .line 1372
    sub-int/2addr v4, v5

    .line 1373
    iget-object v5, v1, Ldit;->g:Ldki;

    .line 1374
    .line 1375
    iget-object v6, v1, Ldit;->H:Landroid/content/Context;

    .line 1376
    .line 1377
    invoke-interface {v5, v6}, Ldki;->c(Landroid/content/Context;)I

    .line 1378
    .line 1379
    .line 1380
    move-result v5

    .line 1381
    add-int/2addr v4, v5

    .line 1382
    new-instance v5, Ldio;

    .line 1383
    .line 1384
    invoke-direct {v5, v3, v4, v2}, Ldio;-><init>(III)V

    .line 1385
    .line 1386
    .line 1387
    invoke-static {v5}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v2

    .line 1391
    iput-object v2, v1, Ldit;->r:Lj$/util/Optional;

    .line 1392
    .line 1393
    iget-object v0, v0, Ldig;->d:Ldit;

    .line 1394
    .line 1395
    iget-object v0, v0, Ldit;->h:Lcnt;

    .line 1396
    .line 1397
    invoke-interface {v0, v8}, Lcnt;->c(I)V

    .line 1398
    .line 1399
    .line 1400
    :cond_31
    :goto_11
    return v8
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
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
.end method
