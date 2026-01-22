.class public final Lfil;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lekb;
.implements Lekj;
.implements Lekg;
.implements Lekf;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/List;

.field public final c:Lope;

.field private final d:Leyp;

.field private final e:Lnco;

.field private final f:Lokh;

.field private final g:Lhdy;

.field private final h:Lhdy;

.field private final i:Lopc;

.field private final j:Landroid/content/SharedPreferences;

.field private final k:Ljava/util/Set;

.field private final l:Ljava/util/Set;

.field private final m:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Leyp;Llxu;Lnco;Lokh;Lhdy;Lhdy;)V
    .locals 38

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    const-string v7, "context"

    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "dismissedAppsManager"

    invoke-static {v2, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "timeSource"

    move-object/from16 v9, p3

    invoke-static {v9, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "predictionTrigger"

    invoke-static {v3, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "echoCoroutineScope"

    invoke-static {v4, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "configReader"

    invoke-static {v5, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "smartspaceConfigReader"

    invoke-static {v6, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lfil;->a:Landroid/content/Context;

    iput-object v2, v0, Lfil;->d:Leyp;

    iput-object v3, v0, Lfil;->e:Lnco;

    iput-object v4, v0, Lfil;->f:Lokh;

    iput-object v5, v0, Lfil;->g:Lhdy;

    iput-object v6, v0, Lfil;->h:Lhdy;

    invoke-virtual/range {p0 .. p0}, Lfil;->i()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static {v2}, Lopf;->a(Ljava/lang/Object;)Lope;

    move-result-object v2

    iput-object v2, v0, Lfil;->c:Lope;

    new-instance v3, Loov;

    invoke-direct {v3, v2}, Loov;-><init>(Lopc;)V

    iput-object v3, v0, Lfil;->i:Lopc;

    .line 2
    const-string v2, "echo_shared_prefs"

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v8}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    iput-object v2, v0, Lfil;->j:Landroid/content/SharedPreferences;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 3
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, v0, Lfil;->k:Ljava/util/Set;

    new-instance v2, Ljava/util/LinkedHashSet;

    .line 4
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v2, v0, Lfil;->l:Ljava/util/Set;

    .line 5
    invoke-interface/range {p6 .. p6}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v2

    const-string v5, "getConfig(...)"

    invoke-static {v2, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lexb;

    .line 6
    invoke-interface/range {p7 .. p7}, Lhdy;->f()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v5}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lfki;

    move-object v5, v3

    check-cast v5, Loov;

    iget-object v3, v3, Loov;->a:Lopc;

    .line 7
    invoke-interface {v3}, Lopc;->c()Ljava/lang/Object;

    move-result-object v3

    .line 8
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 9
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "echoConfig"

    invoke-static {v2, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "echoSmartspaceConfig"

    invoke-static {v6, v5}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v5, 0x18

    new-array v5, v5, [Lfjb;

    new-instance v20, Lfjb;

    sget-object v10, Lfjd;->e:Lfjd;

    const v9, 0x7f130207

    .line 10
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v11

    const-string v15, "getString(...)"

    invoke-static {v11, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v9, 0x7f130206

    .line 11
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v14, Lfje;->b:Lfje;

    const v9, 0x7f1301ed

    .line 12
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    sget-object v18, Lehc;->G:Lehc;

    const/16 v19, 0x208

    const/16 v16, 0x0

    const v17, 0x7f0801de

    const/16 v21, 0x1

    move-object/from16 v9, v20

    move-object/from16 v22, v13

    move-object/from16 v13, v16

    move-object/from16 v23, v15

    move/from16 v15, v17

    move-object/from16 v16, v22

    move/from16 v17, v21

    .line 14
    invoke-direct/range {v9 .. v19}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    aput-object v20, v5, v8

    new-instance v9, Lfjb;

    sget-object v25, Lfjd;->A:Lfjd;

    const v10, 0x7f1301f7

    .line 15
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v11, v23

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {}, Landroid/text/Spannable$Factory;->getInstance()Landroid/text/Spannable$Factory;

    move-result-object v12

    const v13, 0x7f1301f6

    .line 17
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 18
    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v14, 0x7f1301f5

    .line 19
    invoke-virtual {v1, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    filled-new-array {v13}, [Ljava/lang/Object;

    move-result-object v15

    const/4 v8, 0x1

    invoke-static {v15, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v15

    invoke-static {v14, v15}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "format(...)"

    invoke-static {v14, v15}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v15, 0x6

    const/4 v8, 0x0

    .line 20
    invoke-static {v14, v13, v8, v15}, Logy;->F(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    move-result v4

    .line 21
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v8, v4

    .line 22
    invoke-virtual {v12, v14}, Landroid/text/Spannable$Factory;->newSpannable(Ljava/lang/CharSequence;)Landroid/text/Spannable;

    move-result-object v12

    .line 23
    new-instance v13, Lfjc;

    .line 24
    invoke-direct {v13, v1}, Lfjc;-><init>(Landroid/content/Context;)V

    const/16 v14, 0x21

    .line 25
    invoke-interface {v12, v13, v4, v8, v14}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 26
    invoke-static {v12}, Logo;->b(Ljava/lang/Object;)V

    sget-object v29, Lfje;->b:Lfje;

    const v4, 0x7f1301e6

    .line 27
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    iget-boolean v8, v6, Lfki;->d:Z

    if-eqz v8, :cond_0

    if-eqz v3, :cond_0

    const/16 v32, 0x1

    goto :goto_0

    :cond_0
    const/16 v32, 0x0

    :goto_0
    sget-object v33, Lehc;->G:Lehc;

    const v30, 0x7f0801e9

    const/16 v34, 0x200

    .line 29
    const-string v27, ""

    move-object/from16 v24, v9

    move-object/from16 v26, v10

    move-object/from16 v28, v12

    move-object/from16 v31, v4

    invoke-direct/range {v24 .. v34}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v3, 0x1

    aput-object v9, v5, v3

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->f:Lfjd;

    const v4, 0x7f130197

    .line 30
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v8, 0x7f130196

    .line 31
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v9, 0x7f1301ce

    .line 32
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const/16 v26, 0x208

    const/16 v20, 0x0

    const v22, 0x7f08019b

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v8

    move-object/from16 v23, v9

    .line 33
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v4, 0x2

    aput-object v3, v5, v4

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->g:Lfjd;

    const v8, 0x7f130199

    .line 34
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v9, 0x7f130198

    .line 35
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v10, 0x7f1301cf

    .line 36
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801f3

    move-object/from16 v16, v3

    move-object/from16 v18, v8

    move-object/from16 v19, v9

    move-object/from16 v23, v10

    .line 37
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v8, 0x3

    aput-object v3, v5, v8

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->p:Lfjd;

    const v9, 0x7f1301aa

    .line 38
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v10, 0x7f1301a9

    .line 39
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v12, 0x7f1301d6

    .line 40
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v13, v2, Lexb;->F:Z

    sget-object v25, Lehc;->A:Lehc;

    move-object/from16 v16, v3

    move-object/from16 v18, v9

    move-object/from16 v19, v10

    move-object/from16 v23, v12

    move/from16 v24, v13

    .line 41
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v9, 0x4

    aput-object v3, v5, v9

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->i:Lfjd;

    const v10, 0x7f130201

    .line 42
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    iget-boolean v12, v6, Lfki;->f:Z

    if-eqz v12, :cond_1

    const v12, 0x7f130200

    .line 44
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    goto :goto_1

    :cond_1
    const v12, 0x7f1301ff

    .line 45
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    :goto_1
    move-object/from16 v19, v12

    .line 46
    invoke-static/range {v19 .. v19}, Logo;->b(Ljava/lang/Object;)V

    sget-object v21, Lfje;->b:Lfje;

    const v12, 0x7f1301ea

    .line 47
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const/16 v26, 0x208

    const/16 v20, 0x0

    const v22, 0x7f0801f0

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v23, v12

    .line 48
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v10, 0x5

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->j:Lfjd;

    const v10, 0x7f130209

    .line 49
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f130208

    .line 50
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301ee

    .line 51
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801f4

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 52
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    aput-object v3, v5, v15

    new-instance v3, Lfjb;

    sget-object v28, Lfjd;->l:Lfjd;

    const v10, 0x7f1301b6

    .line 53
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301b5

    .line 54
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v32, Lfje;->b:Lfje;

    const v13, 0x7f1301da

    .line 55
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->U:Z

    sget-object v36, Lehc;->G:Lehc;

    const/16 v37, 0x208

    const/16 v31, 0x0

    const v33, 0x7f0801c8

    move-object/from16 v27, v3

    move-object/from16 v29, v10

    move-object/from16 v30, v12

    move-object/from16 v34, v13

    move/from16 v35, v14

    .line 56
    invoke-direct/range {v27 .. v37}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/4 v10, 0x7

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->u:Lfjd;

    const v10, 0x7f1301c3

    .line 57
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301c2

    .line 58
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301e0

    .line 59
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->I:Z

    sget-object v25, Lehc;->H:Lehc;

    const v22, 0x7f0801d6

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    move/from16 v24, v14

    .line 60
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x8

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->c:Lfjd;

    const v10, 0x7f1301a1

    .line 61
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301a0

    .line 62
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301d2

    .line 63
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801af

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 64
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x9

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->d:Lfjd;

    const v10, 0x7f1301fe

    .line 65
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301fd

    .line 66
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301e9

    .line 67
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801b4

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 68
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xa

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->v:Lfjd;

    const v10, 0x7f1301f0

    .line 69
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301ef

    .line 70
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301e4

    .line 71
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->T:Z

    sget-object v25, Lehc;->I:Lehc;

    const v22, 0x7f080107

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    move/from16 v24, v14

    .line 72
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xb

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->k:Lfjd;

    const v10, 0x7f13019b

    .line 73
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f13019a

    .line 74
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301d0

    .line 75
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801e7

    const/16 v24, 0x0

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 76
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xc

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->h:Lfjd;

    const v10, 0x7f1301fc

    .line 77
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301fb

    .line 78
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301e8

    .line 79
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f0801c2

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 80
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xd

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->q:Lfjd;

    const v10, 0x7f13019f

    .line 81
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f13019e

    .line 82
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301d1

    .line 83
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->z:Lehc;

    const v22, 0x7f0801a1

    const/16 v24, 0x0

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 84
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xe

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->r:Lfjd;

    const v10, 0x7f1301b0

    .line 85
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301af

    .line 86
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301d7

    .line 87
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->F:Lehc;

    const v22, 0x7f0801c0

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 88
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0xf

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->t:Lfjd;

    const v10, 0x7f1301f2

    .line 89
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301f1

    .line 90
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301e5

    .line 91
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->H:Z

    sget-object v25, Lehc;->B:Lehc;

    const v22, 0x7f0801cc

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    move/from16 v24, v14

    .line 92
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x10

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->o:Lfjd;

    const v10, 0x7f1301f9

    .line 93
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301f8

    .line 94
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301e7

    .line 95
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->E:Lehc;

    const v22, 0x7f0801ee

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 96
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x11

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->s:Lfjd;

    const v10, 0x7f1301a3

    .line 97
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301a2

    .line 98
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301d3

    .line 99
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->G:Z

    sget-object v25, Lehc;->D:Lehc;

    const v22, 0x7f0801ca

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    move/from16 v24, v14

    .line 100
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x12

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->w:Lfjd;

    const v10, 0x7f1301a5

    .line 101
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301a4

    .line 102
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->b:Lfje;

    const v13, 0x7f1301d4

    .line 103
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v25, Lehc;->G:Lehc;

    const v22, 0x7f080105

    const/16 v24, 0x1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 104
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x13

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->m:Lfjd;

    const v10, 0x7f1301a8

    .line 105
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v12, v2, Lexb;->M:Ljava/lang/String;

    const-string v13, "com.ringapp"

    .line 106
    invoke-static {v12, v13}, Logy;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v12

    if-eqz v12, :cond_2

    const v12, 0x7f1301a6

    .line 107
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    goto :goto_2

    :cond_2
    const v12, 0x7f1301a7

    .line 108
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    :goto_2
    move-object/from16 v19, v12

    .line 109
    invoke-static/range {v19 .. v19}, Logo;->b(Ljava/lang/Object;)V

    sget-object v21, Lfje;->a:Lfje;

    const v12, 0x7f1301d5

    .line 110
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v13, v2, Lexb;->J:Z

    sget-object v25, Lehc;->y:Lehc;

    const/16 v26, 0x208

    const/16 v20, 0x0

    const v22, 0x7f0801b6

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v23, v12

    move/from16 v24, v13

    .line 111
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v10, 0x14

    aput-object v3, v5, v10

    new-instance v3, Lfjb;

    sget-object v17, Lfjd;->n:Lfjd;

    const v10, 0x7f1301b2

    .line 112
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v12, 0x7f1301b1

    .line 113
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v13, 0x7f1301d8

    .line 114
    invoke-virtual {v1, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v14, v2, Lexb;->E:Z

    if-nez v14, :cond_4

    iget-boolean v2, v2, Lexb;->D:Z

    if-eqz v2, :cond_3

    goto :goto_3

    :cond_3
    const/16 v24, 0x0

    goto :goto_4

    :cond_4
    :goto_3
    const/16 v24, 0x1

    :goto_4
    sget-object v25, Lehc;->C:Lehc;

    const/16 v26, 0x208

    const/16 v20, 0x0

    const v22, 0x7f0801c1

    move-object/from16 v16, v3

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move-object/from16 v23, v13

    .line 115
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v2, 0x15

    aput-object v3, v5, v2

    new-instance v2, Lfjb;

    sget-object v17, Lfjd;->y:Lfjd;

    const v3, 0x7f1301c0

    .line 116
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v10, 0x7f1301bf

    .line 117
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->a:Lfje;

    const v12, 0x7f1301df

    .line 118
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    iget-boolean v13, v6, Lfki;->c:Z

    sget-object v25, Lehc;->M:Lehc;

    const v22, 0x7f0801a3

    move-object/from16 v16, v2

    move-object/from16 v18, v3

    move-object/from16 v19, v10

    move-object/from16 v23, v12

    move/from16 v24, v13

    .line 120
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v3, 0x16

    aput-object v2, v5, v3

    new-instance v2, Lfjb;

    sget-object v17, Lfjd;->z:Lfjd;

    const v3, 0x7f130205

    .line 121
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const v10, 0x7f130204

    .line 122
    invoke-virtual {v1, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v21, Lfje;->c:Lfje;

    const v12, 0x7f1301ec

    .line 123
    invoke-virtual {v1, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    iget-boolean v6, v6, Lfki;->e:Z

    sget-object v25, Lehc;->N:Lehc;

    const/16 v26, 0x8

    const v22, 0x7f0801d7

    move-object/from16 v16, v2

    move-object/from16 v18, v3

    move-object/from16 v19, v10

    move-object/from16 v23, v12

    move/from16 v24, v6

    .line 125
    invoke-direct/range {v16 .. v26}, Lfjb;-><init>(Lfjd;Ljava/lang/String;Ljava/lang/String;Landroid/text/Spannable;Lfje;ILjava/lang/String;ZLehc;I)V

    const/16 v3, 0x17

    aput-object v2, v5, v3

    .line 126
    invoke-static {v5}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v0, Lfil;->b:Ljava/util/List;

    .line 127
    sget v2, Lfhx;->a:I

    .line 128
    invoke-static {v1, v7}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v2, 0xd

    new-array v2, v2, [Lfhv;

    new-instance v3, Lfhv;

    sget-object v17, Lfhu;->a:Lfhu;

    const v5, 0x7f1303e6

    .line 129
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v19, "toast_contacts_enabled"

    const/16 v20, 0x1

    .line 130
    const-string v21, "com.google.android.contacts"

    move-object/from16 v16, v3

    move-object/from16 v18, v5

    invoke-direct/range {v16 .. v21}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/4 v5, 0x0

    aput-object v3, v2, v5

    new-instance v3, Lfhv;

    sget-object v17, Lfhu;->b:Lfhu;

    const v5, 0x7f1303ec

    .line 131
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v19, "toast_system_settings_enabled"

    const/16 v20, 0x0

    .line 132
    const-string v21, "com.android.settings"

    move-object/from16 v16, v3

    move-object/from16 v18, v5

    invoke-direct/range {v16 .. v21}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/4 v5, 0x1

    aput-object v3, v2, v5

    new-instance v3, Lfhv;

    sget-object v17, Lfhu;->d:Lfhu;

    const v5, 0x7f1303ea

    .line 133
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v19, "toast_play_enabled"

    const/16 v20, 0x1

    .line 134
    const-string v21, "com.android.vending"

    move-object/from16 v16, v3

    move-object/from16 v18, v5

    invoke-direct/range {v16 .. v21}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v23, Lfhu;->c:Lfhu;

    const v4, 0x7f1303ed

    .line 135
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v25, "toast_tips_enabled"

    const/16 v26, 0x0

    .line 136
    const-string v27, "com.google.android.apps.tips"

    move-object/from16 v22, v3

    move-object/from16 v24, v4

    invoke-direct/range {v22 .. v27}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    aput-object v3, v2, v8

    new-instance v3, Lfhv;

    sget-object v17, Lfhu;->e:Lfhu;

    const v4, 0x7f1303e5

    .line 137
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v19, "toast_clock_enabled"

    const/16 v20, 0x0

    .line 138
    const-string v21, "com.google.android.deskclock"

    move-object/from16 v16, v3

    move-object/from16 v18, v4

    invoke-direct/range {v16 .. v21}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    aput-object v3, v2, v9

    new-instance v3, Lfhv;

    sget-object v23, Lfhu;->f:Lfhu;

    const v4, 0x7f1303ee

    .line 139
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v25, "toast_wallet_enabled"

    .line 140
    const-string v27, "com.google.android.apps.walletnfcrel"

    move-object/from16 v22, v3

    move-object/from16 v24, v4

    invoke-direct/range {v22 .. v27}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/4 v4, 0x5

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v17, Lfhu;->g:Lfhu;

    const v4, 0x7f1303e7

    .line 141
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v19, "toast_files_enabled"

    .line 142
    const-string v21, "com.google.android.apps.nbu.files"

    move-object/from16 v16, v3

    move-object/from16 v18, v4

    invoke-direct/range {v16 .. v21}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    aput-object v3, v2, v15

    new-instance v3, Lfhv;

    sget-object v23, Lfhu;->h:Lfhu;

    const v4, 0x7f1303e4

    .line 143
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v25, "toast_chrome_enabled"

    .line 144
    const-string v27, "com.android.chrome"

    move-object/from16 v22, v3

    move-object/from16 v24, v4

    invoke-direct/range {v22 .. v27}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/4 v4, 0x7

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v13, Lfhu;->i:Lfhu;

    const v4, 0x7f1303e3

    .line 145
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "toast_calendar_enabled"

    const/16 v16, 0x0

    .line 146
    const-string v17, "com.google.android.calendar"

    move-object v12, v3

    invoke-direct/range {v12 .. v17}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/16 v4, 0x8

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v13, Lfhu;->j:Lfhu;

    const v4, 0x7f1303e8

    .line 147
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "toast_keep_enabled"

    .line 148
    const-string v17, "com.google.android.keep"

    move-object v12, v3

    invoke-direct/range {v12 .. v17}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/16 v4, 0x9

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v13, Lfhu;->k:Lfhu;

    const v4, 0x7f1303eb

    .line 149
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "toast_save_enabled"

    .line 150
    const-string v17, ""

    move-object v12, v3

    invoke-direct/range {v12 .. v17}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/16 v4, 0xa

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v13, Lfhu;->l:Lfhu;

    const v4, 0x7f1303e9

    .line 151
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "toast_photos_enabled"

    .line 152
    const-string v17, "com.google.android.apps.photos"

    move-object v12, v3

    invoke-direct/range {v12 .. v17}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/16 v4, 0xb

    aput-object v3, v2, v4

    new-instance v3, Lfhv;

    sget-object v13, Lfhu;->m:Lfhu;

    const v4, 0x7f1303ef

    .line 153
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    invoke-static {v14, v11}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "toast_youtube_enabled"

    .line 154
    const-string v17, "com.google.android.youtube"

    move-object v12, v3

    invoke-direct/range {v12 .. v17}, Lfhv;-><init>(Lfhu;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    const/16 v1, 0xc

    aput-object v3, v2, v1

    .line 155
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v2, Lfhw;

    invoke-direct {v2}, Lfhw;-><init>()V

    .line 156
    invoke-static {v1, v2}, Lobr;->ap(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lfil;->m:Ljava/util/List;

    .line 157
    sget-object v1, Lfli;->a:Llph;

    invoke-virtual {v1}, Llpf;->l()Lloq;

    move-result-object v1

    const-string v2, "EchoSettingsRepository initialized"

    .line 158
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    new-instance v1, Lfid;

    const/4 v2, 0x0

    .line 159
    invoke-direct {v1, v0, v2}, Lfid;-><init>(Lfil;Loei;)V

    move-object/from16 v3, p5

    invoke-static {v3, v2, v2, v1, v8}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    new-instance v1, Lfig;

    .line 160
    invoke-direct {v1, v0, v2}, Lfig;-><init>(Lfil;Loei;)V

    invoke-static {v3, v2, v2, v1, v8}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    return-void
.end method

.method private final k(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lfil;->c(Ljava/lang/String;Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-ne v0, p2, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 18
    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 28
    .line 29
    .line 30
    return-void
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
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    const/4 p0, 0x5

    .line 2
    return p0
    .line 3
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

.method public final b(Ljava/lang/String;Z)V
    .locals 4

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lewd;->a:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "echo_pref_key_master_suggestions_enabled"

    .line 13
    .line 14
    if-nez v0, :cond_e

    .line 15
    .line 16
    const-string v0, "echo_pref_key_hotseat_shortcut_suggestions_enabled"

    .line 17
    .line 18
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_e

    .line 23
    .line 24
    const-string v0, "echo_pref_key_deduping_workspace_0_enabled"

    .line 25
    .line 26
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_e

    .line 31
    .line 32
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_e

    .line 37
    .line 38
    const-string v0, "echo_pref_key_smartspace_oobe_complete"

    .line 39
    .line 40
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_e

    .line 45
    .line 46
    const-string v0, "smartspace_personal_response_shared_pref_key"

    .line 47
    .line 48
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_e

    .line 53
    .line 54
    const-string v0, "smartspace_upcoming_shared_pref_key"

    .line 55
    .line 56
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_e

    .line 61
    .line 62
    const-string v0, "cinematic_wallpaper_warmup_completed"

    .line 63
    .line 64
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_e

    .line 69
    .line 70
    const-string v0, "cinematic_wallpaper_model_requested"

    .line 71
    .line 72
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_e

    .line 77
    .line 78
    const-string v0, "toast_settings_zero_state"

    .line 79
    .line 80
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    goto/16 :goto_5

    .line 87
    .line 88
    :cond_0
    const-string v0, "smartspace_settings_migration_completed_key"

    .line 89
    .line 90
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_2

    .line 95
    .line 96
    iget-object v2, p0, Lfil;->g:Lhdy;

    .line 97
    .line 98
    invoke-interface {v2}, Lhdy;->f()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lexb;

    .line 103
    .line 104
    iget-boolean v2, v2, Lexb;->L:Z

    .line 105
    .line 106
    if-eqz v2, :cond_1

    .line 107
    .line 108
    invoke-direct {p0, p1, p2}, Lfil;->k(Ljava/lang/String;Z)V

    .line 109
    .line 110
    .line 111
    :cond_1
    iget-object v2, p0, Lfil;->a:Landroid/content/Context;

    .line 112
    .line 113
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2, v0, p2}, Landroid/provider/Settings$Secure;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    .line 118
    .line 119
    .line 120
    goto/16 :goto_6

    .line 121
    .line 122
    :cond_2
    const-string v0, "smartspace_pref_personal_results_key"

    .line 123
    .line 124
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_3

    .line 129
    .line 130
    iget-object v2, p0, Lfil;->a:Landroid/content/Context;

    .line 131
    .line 132
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {v2, v0, p2}, Landroid/provider/Settings$Secure;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    .line 137
    .line 138
    .line 139
    goto/16 :goto_6

    .line 140
    .line 141
    :cond_3
    iget-object v0, p0, Lfil;->b:Ljava/util/List;

    .line 142
    .line 143
    new-instance v2, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_4

    .line 161
    .line 162
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Lfjb;

    .line 167
    .line 168
    iget-object v3, v3, Lfjb;->b:Ljava/lang/String;

    .line 169
    .line 170
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_4
    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_b

    .line 179
    .line 180
    iget-object v0, p0, Lfil;->b:Ljava/util/List;

    .line 181
    .line 182
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_6

    .line 191
    .line 192
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    move-object v3, v2

    .line 197
    check-cast v3, Lfjb;

    .line 198
    .line 199
    iget-object v3, v3, Lfjb;->b:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {v3, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_5

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_6
    const/4 v2, 0x0

    .line 209
    :goto_1
    check-cast v2, Lfjb;

    .line 210
    .line 211
    if-nez v2, :cond_7

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_7
    iget-object v0, v2, Lfjb;->a:Lfje;

    .line 215
    .line 216
    invoke-virtual {v0}, Lfje;->ordinal()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_a

    .line 221
    .line 222
    const/4 v3, 0x1

    .line 223
    if-eq v0, v3, :cond_9

    .line 224
    .line 225
    const/4 v3, 0x2

    .line 226
    if-ne v0, v3, :cond_8

    .line 227
    .line 228
    goto :goto_2

    .line 229
    :cond_8
    new-instance p0, Lobz;

    .line 230
    .line 231
    invoke-direct {p0}, Lobz;-><init>()V

    .line 232
    .line 233
    .line 234
    throw p0

    .line 235
    :cond_9
    :goto_2
    iget-object v0, p0, Lfil;->a:Landroid/content/Context;

    .line 236
    .line 237
    iget-object v2, v2, Lfjb;->b:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0, v2, p2}, Landroid/provider/Settings$Secure;->putInt(Landroid/content/ContentResolver;Ljava/lang/String;I)Z

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_a
    invoke-direct {p0, p1, p2}, Lfil;->k(Ljava/lang/String;Z)V

    .line 248
    .line 249
    .line 250
    goto :goto_6

    .line 251
    :cond_b
    iget-object v0, p0, Lfil;->m:Ljava/util/List;

    .line 252
    .line 253
    new-instance v2, Ljava/util/ArrayList;

    .line 254
    .line 255
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v0

    .line 266
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    if-eqz v3, :cond_c

    .line 271
    .line 272
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    check-cast v3, Lfhv;

    .line 277
    .line 278
    iget-object v3, v3, Lfhv;->b:Ljava/lang/String;

    .line 279
    .line 280
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    goto :goto_3

    .line 284
    :cond_c
    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_d

    .line 289
    .line 290
    invoke-direct {p0, p1, p2}, Lfil;->k(Ljava/lang/String;Z)V

    .line 291
    .line 292
    .line 293
    goto :goto_6

    .line 294
    :cond_d
    :goto_4
    return-void

    .line 295
    :cond_e
    :goto_5
    invoke-direct {p0, p1, p2}, Lfil;->k(Ljava/lang/String;Z)V

    .line 296
    .line 297
    .line 298
    :goto_6
    iget-object v0, p0, Lfil;->k:Ljava/util/Set;

    .line 299
    .line 300
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    if-eqz v2, :cond_f

    .line 309
    .line 310
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    check-cast v2, Lofx;

    .line 315
    .line 316
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-interface {v2, p1, v3}, Lofx;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    goto :goto_7

    .line 324
    :cond_f
    invoke-static {p1, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    if-eqz p1, :cond_10

    .line 329
    .line 330
    sget-object p1, Lewd;->a:Ljava/util/Map;

    .line 331
    .line 332
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_10

    .line 345
    .line 346
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    check-cast v0, Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {p0, v0, p2}, Lfil;->b(Ljava/lang/String;Z)V

    .line 353
    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_10
    iget-object p0, p0, Lfil;->e:Lnco;

    .line 357
    .line 358
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    check-cast p0, Lofi;

    .line 363
    .line 364
    invoke-interface {p0}, Lofi;->a()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    return-void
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
.end method

.method public final c(Ljava/lang/String;Z)Z
    .locals 6

    .line 1
    const-string p2, "key"

    .line 2
    .line 3
    invoke-static {p1, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "echo_pref_key_all_apps_suggestions_enabled"

    .line 7
    .line 8
    invoke-static {p1, p2}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lfil;->a:Landroid/content/Context;

    .line 17
    .line 18
    const-string v3, "aiai_reflection_shared_prefs"

    .line 19
    .line 20
    invoke-virtual {v0, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v4, "reflection_pref_key_launcher_app_suggestions_enabled"

    .line 25
    .line 26
    invoke-interface {v0, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-object v4, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 37
    .line 38
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v4, p2, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object v0, p0, Lfil;->a:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Landroid/content/Context;->deleteSharedPreferences(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v0, p0, Lfil;->b:Ljava/util/List;

    .line 55
    .line 56
    new-instance v3, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_2

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Lfjb;

    .line 80
    .line 81
    iget-object v4, v4, Lfjb;->b:Ljava/lang/String;

    .line 82
    .line 83
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    invoke-interface {v3, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_a

    .line 92
    .line 93
    iget-object p2, p0, Lfil;->b:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    :cond_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    move-object v3, v0

    .line 110
    check-cast v3, Lfjb;

    .line 111
    .line 112
    iget-object v3, v3, Lfjb;->b:Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {v3, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_3

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_4
    const/4 v0, 0x0

    .line 122
    :goto_1
    check-cast v0, Lfjb;

    .line 123
    .line 124
    if-nez v0, :cond_5

    .line 125
    .line 126
    return v2

    .line 127
    :cond_5
    iget-object p2, v0, Lfjb;->a:Lfje;

    .line 128
    .line 129
    invoke-virtual {p2}, Lfje;->ordinal()I

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-eqz p2, :cond_8

    .line 134
    .line 135
    if-eq p2, v2, :cond_7

    .line 136
    .line 137
    const/4 p1, 0x2

    .line 138
    if-ne p2, p1, :cond_6

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_6
    new-instance p0, Lobz;

    .line 142
    .line 143
    invoke-direct {p0}, Lobz;-><init>()V

    .line 144
    .line 145
    .line 146
    throw p0

    .line 147
    :cond_7
    :goto_2
    iget-object p0, p0, Lfil;->a:Landroid/content/Context;

    .line 148
    .line 149
    iget-object p1, v0, Lfjb;->b:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-static {p0, p1, v2}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    if-ne p0, v2, :cond_9

    .line 160
    .line 161
    move v1, v2

    .line 162
    goto :goto_3

    .line 163
    :cond_8
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 164
    .line 165
    iget-boolean p2, v0, Lfjb;->e:Z

    .line 166
    .line 167
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    :cond_9
    :goto_3
    return v1

    .line 172
    :cond_a
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    sparse-switch v0, :sswitch_data_0

    .line 179
    .line 180
    .line 181
    :goto_4
    move v1, v2

    .line 182
    goto :goto_6

    .line 183
    :goto_5
    :sswitch_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    goto :goto_4

    .line 187
    :sswitch_1
    const-string p2, "smartspace_upcoming_shared_pref_key"

    .line 188
    .line 189
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result p2

    .line 193
    if-nez p2, :cond_b

    .line 194
    .line 195
    goto :goto_4

    .line 196
    :sswitch_2
    const-string p2, "echo_pref_key_master_suggestions_enabled"

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :sswitch_3
    const-string p2, "smartspace_settings_migration_completed_key"

    .line 200
    .line 201
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    if-nez p2, :cond_b

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :sswitch_4
    const-string p2, "echo_pref_key_smartspace_oobe_complete"

    .line 209
    .line 210
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result p2

    .line 214
    if-nez p2, :cond_b

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :sswitch_5
    const-string p2, "echo_pref_key_deduping_workspace_0_enabled"

    .line 218
    .line 219
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result p2

    .line 223
    if-nez p2, :cond_b

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :sswitch_6
    const-string p2, "smartspace_personal_response_shared_pref_key"

    .line 227
    .line 228
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result p2

    .line 232
    if-nez p2, :cond_b

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :sswitch_7
    const-string p2, "echo_pref_key_hotseat_shortcut_suggestions_enabled"

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :sswitch_8
    const-string p2, "cinematic_wallpaper_warmup_completed"

    .line 239
    .line 240
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p2

    .line 244
    if-nez p2, :cond_b

    .line 245
    .line 246
    goto :goto_4

    .line 247
    :sswitch_9
    const-string p2, "echo_pref_key_hotseat_suggestions_enabled"

    .line 248
    .line 249
    goto :goto_5

    .line 250
    :sswitch_a
    const-string p2, "cinematic_wallpaper_model_requested"

    .line 251
    .line 252
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    if-nez p2, :cond_b

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :cond_b
    :goto_6
    invoke-interface {p0, p1, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 260
    .line 261
    .line 262
    move-result p0

    .line 263
    return p0

    .line 264
    nop

    .line 265
    :sswitch_data_0
    .sparse-switch
        -0x667db027 -> :sswitch_a
        -0x574cac1e -> :sswitch_9
        -0x3b71f535 -> :sswitch_8
        -0x2aff9659 -> :sswitch_7
        -0x291f14e4 -> :sswitch_6
        0xbd0916f -> :sswitch_5
        0xc10ead5 -> :sswitch_4
        0x1617b6c0 -> :sswitch_3
        0x16f1a2f6 -> :sswitch_2
        0x23a638dc -> :sswitch_1
        0x58840b64 -> :sswitch_0
    .end sparse-switch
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
.end method

.method public final d(Ljava/lang/String;I)I
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "echo_pref_key_all_apps_search_educard_shown_count"

    .line 7
    .line 8
    invoke-static {v0, p1}, Logy;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const-string v0, "echo_pref_key_qsb_search_educard_shown_count"

    .line 15
    .line 16
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string v0, "toast_ose_info"

    .line 23
    .line 24
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_1
    :goto_0
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 34
    .line 35
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0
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
.end method

.method public final e(Ljava/lang/String;I)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "echo_pref_key_all_apps_search_educard_shown_count"

    .line 7
    .line 8
    invoke-static {v0, p1}, Logy;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, "echo_pref_key_qsb_search_educard_shown_count"

    .line 15
    .line 16
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const-string v0, "toast_ose_info"

    .line 23
    .line 24
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, p1, v0}, Lfil;->d(Ljava/lang/String;I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-ne v0, p2, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 38
    .line 39
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    :cond_1
    return-void

    .line 46
    :cond_2
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 47
    .line 48
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 57
    .line 58
    .line 59
    return-void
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
.end method

.method public final f(Ljava/lang/String;J)J
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2, p3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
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
.end method

.method public final g(Ljava/lang/String;J)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cinematic_wallpaper_model_build_id"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lfil;->j:Landroid/content/SharedPreferences;

    .line 15
    .line 16
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0, p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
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
.end method

.method public final h(Lofx;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lfil;->k:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lfil;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "selected_search_engine"

    .line 8
    .line 9
    invoke-static {p0, v0}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string v0, "com.google.android.googlequicksearchbox"

    .line 23
    .line 24
    invoke-static {p0, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0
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

.method public final j(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;
    .locals 3

    .line 1
    const-string p2, "key"

    .line 2
    .line 3
    invoke-static {p1, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lfih;->a:Lfih;

    .line 7
    .line 8
    invoke-static {p1, p2}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lfil;->d:Leyp;

    .line 12
    .line 13
    invoke-interface {p0}, Leyp;->a()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-interface {v0, p2}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p0, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-static {p1}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    invoke-direct {p0, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_1

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Lewi;

    .line 73
    .line 74
    const-string v0, "appTarget"

    .line 75
    .line 76
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p2, Lewi;->b:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v1, p2, Lewi;->c:Ljava/lang/String;

    .line 82
    .line 83
    iget p2, p2, Lewi;->d:I

    .line 84
    .line 85
    new-instance v2, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v0, "/#"

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-interface {p0, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_1
    invoke-static {p0}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0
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

.method public final l(Ljava/lang/String;Ljava/util/Set;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "key"

    .line 8
    .line 9
    invoke-static {v1, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_7

    .line 15
    .line 16
    :cond_0
    iget-object v3, v0, Lfil;->d:Leyp;

    .line 17
    .line 18
    invoke-interface {v3}, Leyp;->a()Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    :cond_1
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/4 v7, 0x2

    .line 36
    if-eqz v6, :cond_4

    .line 37
    .line 38
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    check-cast v6, Ljava/lang/String;

    .line 43
    .line 44
    const-string v8, "blockedApp"

    .line 45
    .line 46
    invoke-static {v6, v8}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sget-object v8, Lfli;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {v8}, Llpf;->l()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const-string v9, "Parsing blocked app: %s"

    .line 56
    .line 57
    invoke-interface {v8, v9, v6}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const-string v8, "/#"

    .line 61
    .line 62
    filled-new-array {v8}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-static {v6, v8}, Logy;->O(Ljava/lang/CharSequence;[Ljava/lang/String;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    const/4 v9, 0x3

    .line 75
    const/4 v10, 0x0

    .line 76
    if-eq v8, v9, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    check-cast v7, Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v7}, Logy;->l(Ljava/lang/String;)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    if-eqz v7, :cond_3

    .line 90
    .line 91
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    new-instance v10, Lewi;

    .line 96
    .line 97
    sget-object v12, Levx;->b:Levx;

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    move-object v13, v7

    .line 105
    check-cast v13, Ljava/lang/String;

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    move-object v14, v6

    .line 113
    check-cast v14, Ljava/lang/String;

    .line 114
    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    const/16 v18, 0x30

    .line 118
    .line 119
    const/16 v16, 0x0

    .line 120
    .line 121
    move-object v11, v10

    .line 122
    invoke-direct/range {v11 .. v18}, Lewi;-><init>(Levx;Ljava/lang/String;Ljava/lang/String;ILandroid/content/pm/ShortcutInfo;FI)V

    .line 123
    .line 124
    .line 125
    :cond_3
    :goto_1
    if-eqz v10, :cond_1

    .line 126
    .line 127
    invoke-interface {v4, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_4
    invoke-static {v4}, Lobr;->Z(Ljava/lang/Iterable;)Ljava/util/Collection;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_5

    .line 140
    .line 141
    invoke-static {v3}, Lobr;->ax(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    goto :goto_3

    .line 146
    :cond_5
    instance-of v6, v5, Ljava/util/Set;

    .line 147
    .line 148
    if-eqz v6, :cond_7

    .line 149
    .line 150
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 151
    .line 152
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    :cond_6
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    if-eqz v9, :cond_8

    .line 164
    .line 165
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    move-object v10, v5

    .line 170
    check-cast v10, Ljava/util/Set;

    .line 171
    .line 172
    invoke-interface {v10, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v10

    .line 176
    if-nez v10, :cond_6

    .line 177
    .line 178
    invoke-interface {v6, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_7
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 183
    .line 184
    invoke-direct {v6, v3}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6, v5}, Ljava/util/LinkedHashSet;->removeAll(Ljava/util/Collection;)Z

    .line 188
    .line 189
    .line 190
    :cond_8
    move-object v5, v6

    .line 191
    :goto_3
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    const-string v8, "settings"

    .line 200
    .line 201
    const-string v9, "instant(...)"

    .line 202
    .line 203
    if-eqz v6, :cond_9

    .line 204
    .line 205
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    check-cast v6, Lewi;

    .line 210
    .line 211
    iget-object v10, v0, Lfil;->d:Leyp;

    .line 212
    .line 213
    new-instance v11, Lewk;

    .line 214
    .line 215
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    invoke-static {v12, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-direct {v11, v7, v6, v8, v12}, Lewk;-><init>(ILewi;Ljava/lang/String;Lj$/time/Instant;)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v10, v11}, Leyp;->c(Lewk;)V

    .line 226
    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_9
    invoke-static {v4, v3}, Lobr;->al(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    if-eqz v4, :cond_a

    .line 242
    .line 243
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    check-cast v4, Lewi;

    .line 248
    .line 249
    iget-object v5, v0, Lfil;->d:Leyp;

    .line 250
    .line 251
    new-instance v6, Lewk;

    .line 252
    .line 253
    invoke-static {}, Lj$/time/Instant;->now()Lj$/time/Instant;

    .line 254
    .line 255
    .line 256
    move-result-object v10

    .line 257
    invoke-static {v10, v9}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-direct {v6, v7, v4, v8, v10}, Lewk;-><init>(ILewi;Ljava/lang/String;Lj$/time/Instant;)V

    .line 261
    .line 262
    .line 263
    invoke-interface {v5, v6}, Leyp;->b(Lewk;)V

    .line 264
    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_a
    iget-object v0, v0, Lfil;->l:Ljava/util/Set;

    .line 268
    .line 269
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_b

    .line 278
    .line 279
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    check-cast v3, Lofx;

    .line 284
    .line 285
    invoke-interface {v3, v1, v2}, Lofx;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_b
    :goto_7
    return-void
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
.end method
