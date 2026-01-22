.class public final Lbxk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbxg;


# instance fields
.field private final a:Lbxf;

.field private final b:Lbdy;


# direct methods
.method public constructor <init>(Lbxf;Lbdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbxk;->a:Lbxf;

    .line 5
    .line 6
    iput-object p2, p0, Lbxk;->b:Lbdy;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a(Labs;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Labs;->v()Landroid/view/inputmethod/InlineSuggestionsRequest;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/inputmethod/InlineSuggestionsRequest;->getMaxSuggestionCount()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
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

.method public final b(Labs;)Landroid/os/LocaleList;
    .locals 0

    .line 1
    invoke-virtual {p1}, Labs;->v()Landroid/view/inputmethod/InlineSuggestionsRequest;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Landroid/os/LocaleList;->getEmptyLocaleList()Landroid/os/LocaleList;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/inputmethod/InlineSuggestionsRequest;->getSupportedLocales()Landroid/os/LocaleList;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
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

.method public final synthetic c(Labs;J)Lbrb;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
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

.method public final d(Labs;Lboc;Lbdy;Lbdy;Ljava/util/List;)Lj$/util/Optional;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v6, p4

    move-object/from16 v1, p5

    .line 1
    invoke-virtual/range {p0 .. p1}, Lbxk;->a(Labs;)I

    move-result v2

    if-lez v2, :cond_28

    .line 2
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_27

    iget-object v0, v0, Lbxk;->b:Lbdy;

    .line 3
    invoke-virtual/range {p1 .. p1}, Labs;->v()Landroid/view/inputmethod/InlineSuggestionsRequest;

    move-result-object v2

    move-object/from16 v9, p1

    iget-object v3, v9, Labs;->a:Ljava/lang/Object;

    check-cast v3, Lbqi;

    iget-object v3, v3, Lbqi;->a:Landroid/view/autofill/AutofillId;

    new-instance v4, Ljava/util/ArrayList;

    .line 4
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    if-eqz v2, :cond_26

    .line 5
    invoke-virtual {v2}, Landroid/view/inputmethod/InlineSuggestionsRequest;->getInlinePresentationSpecs()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_11

    .line 6
    :cond_0
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v2}, Landroid/view/inputmethod/InlineSuggestionsRequest;->getMaxSuggestionCount()I

    move-result v6

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v5

    .line 7
    invoke-virtual {v2}, Landroid/view/inputmethod/InlineSuggestionsRequest;->getInlinePresentationSpecs()Ljava/util/List;

    move-result-object v2

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_26

    .line 8
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lboa;

    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, -0x1

    add-int/2addr v10, v11

    invoke-static {v6, v10}, Ljava/lang/Math;->min(II)I

    move-result v10

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/widget/inline/InlinePresentationSpec;

    .line 10
    invoke-virtual {v10}, Landroid/widget/inline/InlinePresentationSpec;->getStyle()Landroid/os/Bundle;

    move-result-object v12

    sget-object v13, Lpf;->a:Ljava/util/Set;

    new-instance v13, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    const-string v14, "androidx.autofill.inline.ui.version:key"

    .line 12
    invoke-virtual {v12, v14}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v12

    if-eqz v12, :cond_2

    .line 13
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v14

    const/4 v15, 0x0

    :goto_1
    if-ge v15, v14, :cond_2

    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 14
    move-object/from16 v11, v16

    check-cast v11, Ljava/lang/String;

    sget-object v7, Lpf;->a:Ljava/util/Set;

    .line 15
    invoke-interface {v7, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 16
    invoke-interface {v13, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v15, v15, 0x1

    const/4 v11, -0x1

    goto :goto_1

    :cond_2
    const-string v7, "androidx.autofill.inline.ui.version:v1"

    .line 17
    invoke-interface {v13, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3

    move-object/from16 p3, v0

    move-object/from16 v17, v2

    move/from16 v19, v5

    move/from16 v20, v6

    goto/16 :goto_10

    :cond_3
    iget-object v7, v0, Lbdy;->a:Ljava/lang/Object;

    new-instance v11, Landroid/content/Intent;

    check-cast v7, Landroid/content/Context;

    const-class v12, Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/AttributionDialogActivity;

    .line 18
    invoke-direct {v11, v7, v12}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v12, v9, Lboa;->d:Lgax;

    iget v12, v12, Lgax;->D:I

    const-string v13, "providerType"

    .line 19
    invoke-virtual {v11, v13, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    iget-object v12, v9, Lboa;->b:Lbnz;

    iget-object v12, v12, Lbnz;->a:Ljava/lang/String;

    const-string v13, "candidate"

    .line 20
    invoke-virtual {v11, v13, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v12, v9, Lboa;->c:Lboq;

    iget-object v12, v12, Lboq;->a:Ljava/lang/String;

    const-string v13, "contentSourcePackage"

    .line 21
    invoke-virtual {v11, v13, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v12, 0xa000000

    .line 22
    invoke-static {v7, v6, v11, v12}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v7

    iget-object v11, v9, Lboa;->j:Lj$/util/Optional;

    .line 23
    new-instance v12, Lbxj;

    invoke-direct {v12}, Lbxj;-><init>()V

    .line 24
    invoke-virtual {v11, v12}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v11

    new-instance v12, Lpg;

    .line 25
    invoke-direct {v12, v7}, Lpg;-><init>(Landroid/app/PendingIntent;)V

    iget-object v7, v9, Lboa;->b:Lbnz;

    iget-object v7, v7, Lbnz;->a:Ljava/lang/String;

    iput-object v7, v12, Lpg;->d:Ljava/lang/CharSequence;

    iget-object v7, v9, Lboa;->d:Lgax;

    const-string v13, "candidateType"

    .line 26
    invoke-static {v7, v13}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    invoke-virtual {v7}, Lgax;->ordinal()I

    move-result v7

    const/4 v13, 0x4

    const/4 v14, 0x0

    if-eq v7, v13, :cond_6

    const/16 v15, 0xa

    if-eq v7, v15, :cond_5

    const/16 v15, 0xb

    if-eq v7, v15, :cond_4

    move-object v7, v14

    goto :goto_2

    .line 28
    :cond_4
    const-string v7, "screenshotMemory"

    goto :goto_2

    :cond_5
    const-string v7, "smartReplyAICore"

    goto :goto_2

    :cond_6
    const-string v7, "smartReply"

    .line 29
    :goto_2
    const-string v15, "aiai"

    if-nez v7, :cond_7

    .line 30
    invoke-static {v15}, Llgq;->m(Ljava/lang/Object;)Llgq;

    move-result-object v7

    goto :goto_3

    .line 31
    :cond_7
    invoke-static {v15, v7}, Llgq;->n(Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    move-result-object v7

    .line 32
    :goto_3
    iput-object v7, v12, Lpg;->e:Ljava/util/List;

    iget-object v7, v9, Lboa;->h:Lj$/util/Optional;

    .line 33
    invoke-static {v12}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v15, Lbxi;

    invoke-direct {v15, v12}, Lbxi;-><init>(Lpg;)V

    invoke-virtual {v7, v15}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    iget-object v7, v12, Lpg;->d:Ljava/lang/CharSequence;

    if-nez v7, :cond_9

    iget-object v7, v12, Lpg;->c:Landroid/graphics/drawable/Icon;

    if-eqz v7, :cond_8

    goto :goto_4

    .line 34
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Title, subtitle, start icon, end icon are all null. Please set value for at least one of them"

    .line 35
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 36
    :cond_9
    :goto_4
    iget-object v7, v12, Lpg;->b:Landroid/app/PendingIntent;

    if-eqz v7, :cond_25

    .line 37
    iget-object v7, v12, Lpg;->c:Landroid/graphics/drawable/Icon;

    const-string v15, "inline_start_icon"

    if-eqz v7, :cond_a

    iget-object v13, v12, Lpg;->a:Landroid/app/slice/Slice$Builder;

    .line 38
    invoke-static {v15}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 39
    invoke-virtual {v13, v7, v14, v8}, Landroid/app/slice/Slice$Builder;->addIcon(Landroid/graphics/drawable/Icon;Ljava/lang/String;Ljava/util/List;)Landroid/app/slice/Slice$Builder;

    :cond_a
    iget-object v7, v12, Lpg;->d:Ljava/lang/CharSequence;

    const-string v8, "inline_title"

    if-eqz v7, :cond_b

    iget-object v13, v12, Lpg;->a:Landroid/app/slice/Slice$Builder;

    move-object/from16 p3, v0

    .line 40
    invoke-static {v8}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 41
    invoke-virtual {v13, v7, v14, v0}, Landroid/app/slice/Slice$Builder;->addText(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/util/List;)Landroid/app/slice/Slice$Builder;

    goto :goto_5

    :cond_b
    move-object/from16 p3, v0

    :goto_5
    iget-object v0, v12, Lpg;->b:Landroid/app/PendingIntent;

    const-string v7, "inline_attribution"

    if-eqz v0, :cond_c

    iget-object v13, v12, Lpg;->a:Landroid/app/slice/Slice$Builder;

    new-instance v14, Landroid/app/slice/Slice$Builder;

    .line 42
    invoke-direct {v14, v13}, Landroid/app/slice/Slice$Builder;-><init>(Landroid/app/slice/Slice$Builder;)V

    move-object/from16 v17, v2

    .line 43
    invoke-static {v7}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 44
    invoke-virtual {v14, v2}, Landroid/app/slice/Slice$Builder;->addHints(Ljava/util/List;)Landroid/app/slice/Slice$Builder;

    move-result-object v2

    .line 45
    invoke-virtual {v2}, Landroid/app/slice/Slice$Builder;->build()Landroid/app/slice/Slice;

    move-result-object v2

    const/4 v14, 0x0

    .line 46
    invoke-virtual {v13, v0, v2, v14}, Landroid/app/slice/Slice$Builder;->addAction(Landroid/app/PendingIntent;Landroid/app/slice/Slice;Ljava/lang/String;)Landroid/app/slice/Slice$Builder;

    goto :goto_6

    :cond_c
    move-object/from16 v17, v2

    :goto_6
    iget-object v0, v12, Lpg;->e:Ljava/util/List;

    if-eqz v0, :cond_d

    iget-object v2, v12, Lpg;->a:Landroid/app/slice/Slice$Builder;

    .line 47
    invoke-virtual {v2, v0}, Landroid/app/slice/Slice$Builder;->addHints(Ljava/util/List;)Landroid/app/slice/Slice$Builder;

    :cond_d
    iget-object v0, v12, Lpg;->a:Landroid/app/slice/Slice$Builder;

    .line 48
    sget v2, Lph;->b:I

    invoke-virtual {v0}, Landroid/app/slice/Slice$Builder;->build()Landroid/app/slice/Slice;

    move-result-object v0

    .line 49
    invoke-virtual {v0}, Landroid/app/slice/Slice;->getItems()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_23

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/app/slice/SliceItem;

    .line 50
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getFormat()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v14

    move-object/from16 v18, v2

    const v2, -0x54d081ca

    move/from16 v19, v5

    if-eq v14, v2, :cond_10

    const v2, 0x36452d

    if-eq v14, v2, :cond_f

    const v2, 0x5faa95b

    if-eq v14, v2, :cond_e

    goto :goto_8

    .line 51
    :cond_e
    const-string v2, "image"

    .line 52
    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, 0x0

    goto :goto_9

    :cond_f
    const-string v2, "text"

    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, 0x1

    goto :goto_9

    :cond_10
    const-string v2, "action"

    invoke-virtual {v13, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, 0x2

    goto :goto_9

    :cond_11
    :goto_8
    const/4 v2, -0x1

    :goto_9
    const-string v14, "inline_content_description"

    const-string v13, "inline_subtitle"

    const-string v5, "inline_end_icon"

    if-eqz v2, :cond_18

    const/4 v1, 0x1

    if-eq v2, v1, :cond_14

    const/4 v1, 0x2

    if-eq v2, v1, :cond_13

    :cond_12
    :goto_a
    const/4 v1, 0x0

    goto/16 :goto_b

    .line 53
    :cond_13
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getAction()Landroid/app/PendingIntent;

    move-result-object v1

    if-eqz v1, :cond_12

    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    move-object v1, v7

    goto :goto_b

    .line 54
    :cond_14
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_15

    goto :goto_a

    .line 55
    :cond_15
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    move-object v1, v8

    goto :goto_b

    .line 56
    :cond_16
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    move-object v1, v13

    goto :goto_b

    .line 57
    :cond_17
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v14}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    move-object v1, v14

    goto :goto_b

    .line 58
    :cond_18
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getIcon()Landroid/graphics/drawable/Icon;

    move-result-object v1

    if-nez v1, :cond_19

    goto :goto_a

    .line 59
    :cond_19
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v15}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a

    move-object v1, v15

    goto :goto_b

    .line 60
    :cond_1a
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getHints()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    move-object v1, v5

    :goto_b
    if-eqz v1, :cond_22

    .line 61
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    move/from16 v20, v6

    const/4 v6, 0x3

    sparse-switch v2, :sswitch_data_0

    goto :goto_c

    .line 62
    :sswitch_0
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    move v1, v6

    goto :goto_d

    :sswitch_1
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/4 v1, 0x4

    goto :goto_d

    :sswitch_2
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/4 v1, 0x0

    goto :goto_d

    :sswitch_3
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/4 v1, 0x2

    goto :goto_d

    :sswitch_4
    invoke-virtual {v1, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/4 v1, 0x5

    goto :goto_d

    :sswitch_5
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/4 v1, 0x1

    goto :goto_d

    :cond_1b
    :goto_c
    const/4 v1, -0x1

    :goto_d
    if-eqz v1, :cond_21

    const/4 v2, 0x1

    if-eq v1, v2, :cond_20

    const/4 v2, 0x2

    if-eq v1, v2, :cond_1f

    if-eq v1, v6, :cond_1e

    const/4 v2, 0x4

    if-eq v1, v2, :cond_1d

    const/4 v5, 0x5

    if-eq v1, v5, :cond_1c

    :goto_e
    move-object/from16 v1, p5

    move-object/from16 v2, v18

    move/from16 v5, v19

    move/from16 v6, v20

    goto/16 :goto_7

    .line 63
    :cond_1c
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getText()Ljava/lang/CharSequence;

    goto :goto_e

    .line 64
    :cond_1d
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getAction()Landroid/app/PendingIntent;

    goto :goto_e

    :cond_1e
    const/4 v2, 0x4

    .line 65
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getIcon()Landroid/graphics/drawable/Icon;

    goto :goto_e

    :cond_1f
    const/4 v2, 0x4

    .line 66
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getIcon()Landroid/graphics/drawable/Icon;

    goto :goto_e

    :cond_20
    const/4 v2, 0x4

    .line 67
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    goto :goto_e

    :cond_21
    const/4 v2, 0x4

    .line 68
    invoke-virtual {v12}, Landroid/app/slice/SliceItem;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    goto :goto_e

    :cond_22
    move-object/from16 v1, p5

    move-object/from16 v2, v18

    move/from16 v5, v19

    goto/16 :goto_7

    :cond_23
    move/from16 v19, v5

    move/from16 v20, v6

    .line 69
    invoke-virtual {v11, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/slice/Slice;

    .line 70
    new-instance v1, Landroid/service/autofill/InlinePresentation;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v10, v2}, Landroid/service/autofill/InlinePresentation;-><init>(Landroid/app/slice/Slice;Landroid/widget/inline/InlinePresentationSpec;Z)V

    iget-object v0, v9, Lboa;->i:Lj$/util/Optional;

    .line 71
    new-instance v2, Lbxl;

    const/4 v5, 0x1

    invoke-direct {v2, v5}, Lbxl;-><init>(I)V

    invoke-virtual {v0, v2}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/IntentSender;

    .line 72
    new-instance v5, Landroid/service/autofill/Dataset$Builder;

    invoke-direct {v5, v1}, Landroid/service/autofill/Dataset$Builder;-><init>(Landroid/service/autofill/InlinePresentation;)V

    iget-object v1, v9, Lboa;->a:Ljava/lang/String;

    .line 73
    invoke-virtual {v5, v1}, Landroid/service/autofill/Dataset$Builder;->setId(Ljava/lang/String;)Landroid/service/autofill/Dataset$Builder;

    move-result-object v1

    .line 74
    invoke-virtual {v1, v0}, Landroid/service/autofill/Dataset$Builder;->setAuthentication(Landroid/content/IntentSender;)Landroid/service/autofill/Dataset$Builder;

    move-result-object v1

    iget-object v5, v9, Lboa;->b:Lbnz;

    iget-object v5, v5, Lbnz;->c:Lj$/util/Optional;

    .line 75
    invoke-virtual {v5}, Lj$/util/Optional;->isPresent()Z

    if-nez v0, :cond_24

    iget-object v0, v9, Lboa;->j:Lj$/util/Optional;

    .line 76
    new-instance v2, Lbxl;

    const/4 v5, 0x0

    invoke-direct {v2, v5}, Lbxl;-><init>(I)V

    .line 77
    invoke-virtual {v0, v2}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v0

    iget-object v2, v9, Lboa;->b:Lbnz;

    iget-object v2, v2, Lbnz;->a:Ljava/lang/String;

    .line 78
    invoke-static {v2}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    move-result-object v2

    invoke-virtual {v0, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Landroid/view/autofill/AutofillValue;

    goto :goto_f

    :cond_24
    move-object v14, v2

    .line 79
    :goto_f
    invoke-virtual {v1, v3, v14}, Landroid/service/autofill/Dataset$Builder;->setValue(Landroid/view/autofill/AutofillId;Landroid/view/autofill/AutofillValue;)Landroid/service/autofill/Dataset$Builder;

    .line 80
    invoke-virtual {v1}, Landroid/service/autofill/Dataset$Builder;->build()Landroid/service/autofill/Dataset;

    move-result-object v0

    .line 81
    invoke-interface {v4, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_10
    add-int/lit8 v6, v20, 0x1

    move-object/from16 v0, p3

    move-object/from16 v1, p5

    move-object/from16 v2, v17

    move/from16 v5, v19

    goto/16 :goto_0

    .line 82
    :cond_25
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Attribution intent cannot be null."

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 84
    :cond_26
    :goto_11
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_27

    .line 85
    new-instance v0, Landroid/service/autofill/augmented/FillResponse$Builder;

    invoke-direct {v0}, Landroid/service/autofill/augmented/FillResponse$Builder;-><init>()V

    move-object/from16 v1, p2

    iget-object v1, v1, Lboc;->a:Ljava/lang/String;

    new-instance v2, Landroid/os/Bundle;

    .line 86
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    const-string v3, "requestId"

    .line 87
    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    invoke-virtual {v0, v2}, Landroid/service/autofill/augmented/FillResponse$Builder;->setClientState(Landroid/os/Bundle;)Landroid/service/autofill/augmented/FillResponse$Builder;

    move-result-object v0

    .line 89
    invoke-virtual {v0, v4}, Landroid/service/autofill/augmented/FillResponse$Builder;->setInlineSuggestions(Ljava/util/List;)Landroid/service/autofill/augmented/FillResponse$Builder;

    move-result-object v0

    .line 90
    invoke-virtual {v0}, Landroid/service/autofill/augmented/FillResponse$Builder;->build()Landroid/service/autofill/augmented/FillResponse;

    move-result-object v0

    .line 91
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    goto/16 :goto_13

    .line 92
    :cond_27
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    goto/16 :goto_13

    :cond_28
    move-object/from16 v9, p1

    .line 93
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2a

    iget-object v7, v0, Lbxk;->a:Lbxf;

    move-object/from16 v0, p5

    const/4 v1, 0x0

    .line 94
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lboa;

    new-instance v10, Lbxc;

    move-object v0, v10

    move-object v1, v7

    move-object/from16 v2, p1

    move-object/from16 v3, p4

    move-object/from16 v4, p3

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Lbxc;-><init>(Lbxf;Labs;Lbdy;Lbdy;Lboa;)V

    new-instance v11, Lbxd;

    const/4 v5, 0x0

    move-object v0, v11

    move-object/from16 v2, p4

    move-object/from16 v3, p1

    move-object v4, v8

    invoke-direct/range {v0 .. v5}, Lbxd;-><init>(Lbxf;Lbdy;Labs;Lboa;I)V

    iget-object v0, v8, Lboa;->j:Lj$/util/Optional;

    .line 95
    new-instance v1, Lbxe;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lbxe;-><init>(I)V

    .line 96
    invoke-virtual {v0, v1}, Lj$/util/Optional;->flatMap(Ljava/util/function/Function;)Lj$/util/Optional;

    move-result-object v0

    new-instance v1, Lbxb;

    invoke-direct {v1, v7, v8, v10, v11}, Lbxb;-><init>(Lbxf;Lboa;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 97
    invoke-virtual {v0, v1}, Lj$/util/Optional;->orElseGet(Ljava/util/function/Supplier;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iget-object v1, v7, Lbxf;->e:Lbdy;

    iget-object v2, v1, Lbdy;->a:Ljava/lang/Object;

    check-cast v2, Lbdy;

    .line 98
    invoke-virtual {v2}, Lbdy;->f()I

    move-result v2

    int-to-double v2, v2

    iget-object v1, v1, Lbdy;->a:Ljava/lang/Object;

    const-wide v4, 0x3fecccccc0000000L    # 0.8999999761581421

    mul-double/2addr v2, v4

    double-to-int v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    .line 99
    invoke-static {v2, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    check-cast v1, Lbdy;

    .line 100
    invoke-virtual {v1}, Lbdy;->e()I

    move-result v1

    int-to-double v7, v1

    mul-double/2addr v7, v4

    double-to-int v1, v7

    const/high16 v3, -0x80000000

    .line 101
    invoke-static {v1, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    .line 102
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->measure(II)V

    new-instance v1, Landroid/graphics/Rect;

    .line 103
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    move-result v2

    .line 104
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    move-result v3

    const/4 v4, 0x0

    invoke-direct {v1, v4, v4, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 105
    invoke-virtual/range {p1 .. p1}, Labs;->t()Landroid/service/autofill/augmented/PresentationParams;

    move-result-object v2

    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 106
    invoke-virtual {v2}, Landroid/service/autofill/augmented/PresentationParams;->getSuggestionArea()Landroid/service/autofill/augmented/PresentationParams$Area;

    move-result-object v2

    invoke-static {v2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 107
    invoke-virtual {v2}, Landroid/service/autofill/augmented/PresentationParams$Area;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v3, v1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    iget-object v1, v6, Lbdy;->a:Ljava/lang/Object;

    check-cast v1, Landroid/service/autofill/augmented/FillWindow;

    const-wide/16 v3, 0x0

    .line 108
    invoke-virtual {v1, v2, v0, v3, v4}, Landroid/service/autofill/augmented/FillWindow;->update(Landroid/service/autofill/augmented/PresentationParams$Area;Landroid/view/View;J)Z

    move-result v0

    const-string v1, "addSuggestionViewToFillWindow"

    const-string v2, "com/google/android/apps/miphone/aiai/autofill/connector/FillWindowUi"

    const-string v3, "FillWindowUi.java"

    if-nez v0, :cond_29

    sget-object v0, Lbxf;->a:Llph;

    invoke-virtual {v0}, Llpf;->m()Lloq;

    move-result-object v0

    const/16 v4, 0x38

    .line 109
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v1, "Encountered issue updating augmented autofill window view."

    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    goto :goto_12

    .line 110
    :cond_29
    sget-object v0, Lbxf;->a:Llph;

    invoke-virtual {v0}, Llpf;->m()Lloq;

    move-result-object v0

    const/16 v4, 0x3c

    .line 111
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    move-result-object v0

    check-cast v0, Llpe;

    const-string v1, "Showing augmented autofill suggestion."

    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 112
    new-instance v0, Landroid/service/autofill/augmented/FillResponse$Builder;

    invoke-direct {v0}, Landroid/service/autofill/augmented/FillResponse$Builder;-><init>()V

    iget-object v1, v6, Lbdy;->a:Ljava/lang/Object;

    check-cast v1, Landroid/service/autofill/augmented/FillWindow;

    invoke-virtual {v0, v1}, Landroid/service/autofill/augmented/FillResponse$Builder;->setFillWindow(Landroid/service/autofill/augmented/FillWindow;)Landroid/service/autofill/augmented/FillResponse$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/service/autofill/augmented/FillResponse$Builder;->build()Landroid/service/autofill/augmented/FillResponse;

    move-result-object v0

    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    goto :goto_13

    .line 113
    :cond_2a
    :goto_12
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    :goto_13
    return-object v0

    :sswitch_data_0
    .sparse-switch
        -0x6abe4902 -> :sswitch_5
        -0x4ba4ed70 -> :sswitch_4
        -0x8a61864 -> :sswitch_3
        0x2b761132 -> :sswitch_2
        0x3ccd73d9 -> :sswitch_1
        0x76e72843 -> :sswitch_0
    .end sparse-switch
.end method

.method public final e(Lpac;)Llgq;
    .locals 4

    .line 1
    iget-object p0, p1, Lpac;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->getFillEventHistory()Landroid/service/autofill/FillEventHistory;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget p0, Llgq;->d:I

    .line 12
    .line 13
    sget-object p0, Llmc;->a:Llgq;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroid/service/autofill/FillEventHistory;->getEvents()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    sget p0, Llgq;->d:I

    .line 23
    .line 24
    sget-object p0, Llmc;->a:Llgq;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    sget p1, Llgq;->d:I

    .line 28
    .line 29
    new-instance p1, Llgl;

    .line 30
    .line 31
    invoke-direct {p1}, Llgl;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :cond_2
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/service/autofill/FillEventHistory$Event;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/service/autofill/FillEventHistory$Event;->getClientState()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    const-string v2, "requestId"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v1, 0x0

    .line 64
    :goto_1
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/service/autofill/FillEventHistory$Event;->getDatasetId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v0}, Landroid/service/autofill/FillEventHistory$Event;->getType()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    const/4 v0, 0x1

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    const/4 v0, 0x0

    .line 83
    :goto_2
    new-instance v3, Lbnx;

    .line 84
    .line 85
    invoke-direct {v3, v1, v2, v0}, Lbnx;-><init>(Ljava/lang/String;Lj$/util/Optional;Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v3}, Llgl;->h(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_5
    invoke-virtual {p1}, Llgl;->g()Llgq;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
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

.method public final f(Lpac;Landroid/content/ComponentName;Lbqi;)Z
    .locals 7

    .line 1
    iget-object p0, p3, Lbqi;->a:Landroid/view/autofill/AutofillId;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, Lpac;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p0}, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->requestAutofill(Landroid/content/ComponentName;Landroid/view/autofill/AutofillId;)Z

    .line 8
    .line 9
    .line 10
    move-result p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p0

    .line 13
    move-object v6, p0

    .line 14
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v3, "requestAutofill"

    .line 21
    .line 22
    const/16 v4, 0x63

    .line 23
    .line 24
    const-string v1, "Failed to requestAutofill."

    .line 25
    .line 26
    const-string v2, "com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1"

    .line 27
    .line 28
    const-string v5, "AiAiAugmentedAutofillService.java"

    .line 29
    .line 30
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    :goto_0
    return p0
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
.end method
