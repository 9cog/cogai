.class public final Lfzl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfyn;
.implements Ljad;


# static fields
.field public static final a:Llph;

.field public static final b:Ljava/lang/String;


# instance fields
.field public final c:Lfyl;

.field public d:Ljava/util/List;

.field public final e:Ldpe;

.field public final f:Lnzn;

.field private final g:Lfze;

.field private final h:Ljava/util/Set;

.field private final i:Lokh;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lflt;->a:Llph;

    .line 2
    .line 3
    const-string v1, "people(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfzl;->a:Llph;

    .line 9
    .line 10
    const-string v0, "getSimpleName(...)"

    .line 11
    .line 12
    const-string v1, "fzl"

    .line 13
    .line 14
    invoke-static {v1, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lfzl;->b:Ljava/lang/String;

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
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

.method public constructor <init>(Lfyl;Lfze;Lfzo;Lnzn;Liys;Llxu;)V
    .locals 1

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "labelerProvider"

    .line 7
    .line 8
    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "diagnosticsLogger"

    .line 12
    .line 13
    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "chronicle"

    .line 17
    .line 18
    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "timeSource"

    .line 22
    .line 23
    invoke-static {p6, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lfzl;->c:Lfyl;

    .line 30
    .line 31
    iput-object p2, p0, Lfzl;->g:Lfze;

    .line 32
    .line 33
    iput-object p4, p0, Lfzl;->f:Lnzn;

    .line 34
    .line 35
    sget-object p1, Lodc;->a:Lodc;

    .line 36
    .line 37
    iput-object p1, p0, Lfzl;->d:Ljava/util/List;

    .line 38
    .line 39
    const-class p1, Ldpe;

    .line 40
    .line 41
    invoke-static {p1}, Lobr;->y(Ljava/lang/Object;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lfzl;->h:Ljava/util/Set;

    .line 46
    .line 47
    new-instance p1, Liyx;

    .line 48
    .line 49
    const-class p2, Ldpe;

    .line 50
    .line 51
    const/4 p4, 0x0

    .line 52
    invoke-direct {p1, p2, p0, p4}, Liyx;-><init>(Ljava/lang/Class;Ljad;Ljay;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p5, p1}, Liys;->a(Liyx;)Liyt;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ldpe;

    .line 60
    .line 61
    iput-object p1, p0, Lfzl;->e:Ldpe;

    .line 62
    .line 63
    sget-object p1, Lefh;->a:Loms;

    .line 64
    .line 65
    sget-object p1, Lefh;->h:Lold;

    .line 66
    .line 67
    new-instance p2, Lokg;

    .line 68
    .line 69
    const-string p4, "LabelingPipelineImpl"

    .line 70
    .line 71
    invoke-direct {p2, p4}, Lokg;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2}, Loec;->plus(Loeo;)Loeo;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Logy;->U(Loeo;)Lokh;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lfzl;->i:Lokh;

    .line 83
    .line 84
    new-instance p1, Lfzh;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Lfzh;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p3, Lfzo;->b:Lfvz;

    .line 90
    .line 91
    new-instance p2, Lfzm;

    .line 92
    .line 93
    invoke-direct {p2, p1, p3}, Lfzm;-><init>(Loft;Lfzo;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, p2}, Lfvz;->g(Lhel;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, p3, Lfzo;->b:Lfvz;

    .line 100
    .line 101
    iget-object p0, p0, Lfvz;->a:Ljava/util/Set;

    .line 102
    .line 103
    check-cast p0, Llmi;

    .line 104
    .line 105
    invoke-virtual {p0}, Llmi;->br()Llnq;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-eqz p2, :cond_0

    .line 114
    .line 115
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    check-cast p2, Lfvx;

    .line 120
    .line 121
    invoke-interface {p2}, Lfvx;->b()V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_0
    iget-object p0, p3, Lfzo;->a:Lekz;

    .line 126
    .line 127
    invoke-interface {p0}, Lekz;->c()Lilk;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    new-instance p2, Lfzn;

    .line 132
    .line 133
    invoke-direct {p2, p1, p3}, Lfzn;-><init>(Loft;Lfzo;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {p0, p2}, Lilk;->a(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3}, Lfzo;->a()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-interface {p1, p0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    return-void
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
.end method


# virtual methods
.method public final a(Lfyk;)V
    .locals 30

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    iget-object v0, v9, Lfzl;->d:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "labeling with "

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, " labelers"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v11

    .line 30
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lj$/time/Instant;->toEpochMilli()J

    .line 35
    .line 36
    .line 37
    move-result-wide v12

    .line 38
    sget-object v0, Lfzl;->a:Llph;

    .line 39
    .line 40
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "[%s] Start Labeling ConversationEntities :\n [%s]."

    .line 45
    .line 46
    sget-object v2, Lfzl;->b:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {v0, v1, v2, v10}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v9, Lfzl;->d:Ljava/util/List;

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v14

    .line 57
    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const-string v1, "[%s] %s begins at time: %d"

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lfxi;

    .line 70
    .line 71
    invoke-static {v0}, Lfye;->h(Lfxi;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-interface {v0}, Lfxi;->b()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v16

    .line 83
    iget-object v6, v10, Lfyk;->a:Lfww;

    .line 84
    .line 85
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Lj$/time/Instant;->toEpochMilli()J

    .line 90
    .line 91
    .line 92
    move-result-wide v17

    .line 93
    iget-object v5, v9, Lfzl;->g:Lfze;

    .line 94
    .line 95
    const-string v2, "labeler"

    .line 96
    .line 97
    invoke-static {v0, v2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v2, v10, Lfyk;->a:Lfww;

    .line 101
    .line 102
    invoke-virtual {v5, v2, v0}, Lfze;->a(Lfxd;Lfxi;)Lfxh;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    sget-object v2, Lfyr;->a:Llph;

    .line 107
    .line 108
    invoke-interface {v0}, Lfxi;->e()Lfxf;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    sget-object v3, Lfzl;->b:Ljava/lang/String;

    .line 113
    .line 114
    const-string v8, "labelConversationFragment"

    .line 115
    .line 116
    invoke-static {v8, v0, v2, v3}, Lfyr;->a(Ljava/lang/String;Lfxi;Lfxf;Ljava/lang/String;)Lfxf;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    iget-object v2, v4, Lfxh;->a:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v2, Lfww;

    .line 123
    .line 124
    iget-object v15, v2, Lfww;->a:Lfvk;

    .line 125
    .line 126
    iget-object v15, v15, Lfvk;->a:Ljava/lang/String;

    .line 127
    .line 128
    move-object/from16 v19, v4

    .line 129
    .line 130
    iget-object v4, v2, Lfww;->i:Lj$/time/Instant;

    .line 131
    .line 132
    iget-object v2, v2, Lfww;->b:Lfvu;

    .line 133
    .line 134
    iget-object v2, v2, Lfvu;->a:Ljava/lang/String;

    .line 135
    .line 136
    move-object/from16 v20, v2

    .line 137
    .line 138
    move-object v2, v5

    .line 139
    move-object/from16 v21, v14

    .line 140
    .line 141
    move-object v14, v3

    .line 142
    move-object v3, v15

    .line 143
    move-object/from16 v15, v19

    .line 144
    .line 145
    move-object/from16 v19, v11

    .line 146
    .line 147
    move-object v11, v5

    .line 148
    move-object/from16 v5, v20

    .line 149
    .line 150
    move-wide/from16 v22, v12

    .line 151
    .line 152
    move-object v12, v6

    .line 153
    move-object v6, v0

    .line 154
    move-object v13, v7

    .line 155
    move-object v7, v8

    .line 156
    invoke-virtual/range {v2 .. v7}, Lfze;->b(Ljava/lang/String;Lj$/time/Instant;Ljava/lang/String;Lfxi;Lfxf;)V

    .line 157
    .line 158
    .line 159
    invoke-interface {v0}, Lfxi;->c()Ljava/util/Set;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v15, v2, v8}, Lfxh;->a(Ljava/util/Set;Lfxf;)Lfxh;

    .line 164
    .line 165
    .line 166
    iget-object v2, v10, Lfyk;->b:Lfxa;

    .line 167
    .line 168
    invoke-virtual {v11, v2, v0}, Lfze;->a(Lfxd;Lfxi;)Lfxh;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    invoke-interface {v0}, Lfxi;->f()Lfxf;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    const-string v3, "labelConversationThread"

    .line 177
    .line 178
    invoke-static {v3, v0, v2, v14}, Lfyr;->a(Ljava/lang/String;Lfxi;Lfxf;Ljava/lang/String;)Lfxf;

    .line 179
    .line 180
    .line 181
    move-result-object v14

    .line 182
    iget-object v2, v8, Lfxh;->a:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v2, Lfxa;

    .line 185
    .line 186
    iget-object v3, v2, Lfxa;->a:Lfvl;

    .line 187
    .line 188
    iget-object v3, v3, Lfvl;->a:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v4, v2, Lfxa;->e:Lj$/time/Instant;

    .line 191
    .line 192
    iget-object v2, v2, Lfxa;->b:Lfvu;

    .line 193
    .line 194
    iget-object v5, v2, Lfvu;->a:Ljava/lang/String;

    .line 195
    .line 196
    move-object v2, v11

    .line 197
    move-object v7, v14

    .line 198
    invoke-virtual/range {v2 .. v7}, Lfze;->b(Ljava/lang/String;Lj$/time/Instant;Ljava/lang/String;Lfxi;Lfxf;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v0}, Lfxi;->c()Ljava/util/Set;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {v8, v2, v14}, Lfxh;->a(Ljava/util/Set;Lfxf;)Lfxh;

    .line 206
    .line 207
    .line 208
    iget-object v2, v10, Lfyk;->c:Ljava/util/Collection;

    .line 209
    .line 210
    new-instance v3, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-static {v2}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 217
    .line 218
    .line 219
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-eqz v4, :cond_0

    .line 228
    .line 229
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    check-cast v4, Lfxk;

    .line 234
    .line 235
    invoke-virtual {v11, v4, v0}, Lfze;->a(Lfxd;Lfxi;)Lfxh;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_0
    new-instance v8, Ljava/util/ArrayList;

    .line 244
    .line 245
    invoke-static {v3}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 250
    .line 251
    .line 252
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 253
    .line 254
    .line 255
    move-result-object v14

    .line 256
    :goto_2
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_1

    .line 261
    .line 262
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    move-object v15, v2

    .line 267
    check-cast v15, Lfxh;

    .line 268
    .line 269
    iget-object v2, v15, Lfxh;->a:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v2, Lfxk;

    .line 272
    .line 273
    invoke-interface {v0}, Lfxi;->g()Lfxf;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    sget-object v4, Lfzl;->b:Ljava/lang/String;

    .line 278
    .line 279
    const-string v5, "labelParticipant"

    .line 280
    .line 281
    invoke-static {v5, v0, v3, v4}, Lfyr;->a(Ljava/lang/String;Lfxi;Lfxf;Ljava/lang/String;)Lfxf;

    .line 282
    .line 283
    .line 284
    move-result-object v7

    .line 285
    iget-object v3, v2, Lfxk;->a:Lfvn;

    .line 286
    .line 287
    iget-object v3, v3, Lfvn;->a:Ljava/lang/String;

    .line 288
    .line 289
    iget-object v4, v2, Lfxk;->e:Lj$/time/Instant;

    .line 290
    .line 291
    iget-object v2, v2, Lfxk;->c:Lfvu;

    .line 292
    .line 293
    iget-object v5, v2, Lfvu;->a:Ljava/lang/String;

    .line 294
    .line 295
    move-object v2, v11

    .line 296
    move-object v6, v0

    .line 297
    move-object/from16 v20, v7

    .line 298
    .line 299
    invoke-virtual/range {v2 .. v7}, Lfze;->b(Ljava/lang/String;Lj$/time/Instant;Ljava/lang/String;Lfxi;Lfxf;)V

    .line 300
    .line 301
    .line 302
    invoke-interface {v0}, Lfxi;->c()Ljava/util/Set;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    move-object/from16 v3, v20

    .line 307
    .line 308
    invoke-virtual {v15, v2, v3}, Lfxh;->a(Ljava/util/Set;Lfxf;)Lfxh;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-interface {v8, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_2

    .line 316
    :cond_1
    iget-object v2, v12, Lfww;->b:Lfvu;

    .line 317
    .line 318
    const-string v3, "Labeler "

    .line 319
    .line 320
    invoke-virtual {v3, v13}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    sget-object v4, Lfzl;->a:Llph;

    .line 325
    .line 326
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    sget-object v6, Lfzl;->b:Ljava/lang/String;

    .line 331
    .line 332
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 333
    .line 334
    .line 335
    move-result-object v7

    .line 336
    invoke-interface {v5, v1, v6, v3, v7}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 344
    .line 345
    .line 346
    move-result-wide v11

    .line 347
    invoke-virtual {v4}, Llpf;->l()Lloq;

    .line 348
    .line 349
    .line 350
    move-result-object v24

    .line 351
    sub-long v4, v11, v17

    .line 352
    .line 353
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 354
    .line 355
    .line 356
    move-result-object v29

    .line 357
    const-string v25, "[%s] %s ends at time: %d (took %dms)"

    .line 358
    .line 359
    move-object/from16 v26, v3

    .line 360
    .line 361
    move-object/from16 v27, v6

    .line 362
    .line 363
    move-object/from16 v28, v7

    .line 364
    .line 365
    invoke-interface/range {v24 .. v29}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    iget-object v13, v9, Lfzl;->i:Lokh;

    .line 369
    .line 370
    new-instance v14, Lfzi;

    .line 371
    .line 372
    iget-object v2, v2, Lfvu;->a:Ljava/lang/String;

    .line 373
    .line 374
    const/4 v8, 0x0

    .line 375
    move-object v15, v0

    .line 376
    move-object v0, v14

    .line 377
    move-object/from16 v1, p0

    .line 378
    .line 379
    move-wide v3, v11

    .line 380
    move-wide/from16 v5, v17

    .line 381
    .line 382
    move-object/from16 v7, v16

    .line 383
    .line 384
    const/4 v11, 0x0

    .line 385
    invoke-direct/range {v0 .. v8}, Lfzi;-><init>(Lfzl;Ljava/lang/String;JJLjava/lang/String;Loei;)V

    .line 386
    .line 387
    .line 388
    const/4 v0, 0x3

    .line 389
    invoke-static {v13, v11, v11, v14, v0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 390
    .line 391
    .line 392
    iget-object v0, v9, Lfzl;->f:Lnzn;

    .line 393
    .line 394
    new-instance v1, Lfzk;

    .line 395
    .line 396
    const/4 v2, 0x1

    .line 397
    invoke-direct {v1, v15, v2}, Lfzk;-><init>(Ljava/lang/Object;I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v1}, Lnzn;->F(Lofi;)V

    .line 401
    .line 402
    .line 403
    move-object/from16 v11, v19

    .line 404
    .line 405
    move-object/from16 v14, v21

    .line 406
    .line 407
    move-wide/from16 v12, v22

    .line 408
    .line 409
    goto/16 :goto_0

    .line 410
    .line 411
    :cond_2
    move-object/from16 v19, v11

    .line 412
    .line 413
    move-wide/from16 v22, v12

    .line 414
    .line 415
    const/4 v11, 0x0

    .line 416
    iget-object v0, v10, Lfyk;->a:Lfww;

    .line 417
    .line 418
    sget-object v2, Lfzl;->a:Llph;

    .line 419
    .line 420
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    sget-object v5, Lfzl;->b:Ljava/lang/String;

    .line 425
    .line 426
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 427
    .line 428
    .line 429
    move-result-object v6

    .line 430
    move-object/from16 v4, v19

    .line 431
    .line 432
    invoke-interface {v3, v1, v5, v4, v6}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 440
    .line 441
    .line 442
    move-result-wide v12

    .line 443
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    sub-long v7, v12, v22

    .line 448
    .line 449
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    const-string v3, "[%s] %s ends at time: %d (took %dms)"

    .line 454
    .line 455
    invoke-interface/range {v2 .. v7}, Llpe;->L(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    iget-object v10, v9, Lfzl;->i:Lokh;

    .line 459
    .line 460
    iget-object v0, v0, Lfww;->b:Lfvu;

    .line 461
    .line 462
    new-instance v14, Lfzi;

    .line 463
    .line 464
    iget-object v2, v0, Lfvu;->a:Ljava/lang/String;

    .line 465
    .line 466
    const/4 v8, 0x0

    .line 467
    const-string v7, "LabelingPipelineImpl"

    .line 468
    .line 469
    move-object v0, v14

    .line 470
    move-object/from16 v1, p0

    .line 471
    .line 472
    move-wide v3, v12

    .line 473
    move-wide/from16 v5, v22

    .line 474
    .line 475
    invoke-direct/range {v0 .. v8}, Lfzi;-><init>(Lfzl;Ljava/lang/String;JJLjava/lang/String;Loei;)V

    .line 476
    .line 477
    .line 478
    const/4 v0, 0x3

    .line 479
    invoke-static {v10, v11, v11, v14, v0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 480
    .line 481
    .line 482
    return-void
.end method

.method public final synthetic c()Ljava/util/Set;
    .locals 0

    .line 1
    invoke-static {p0}, Lhjl;->x(Ljad;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final d()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lfzl;->h:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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
