.class final Lmjm;
.super Lmkd;
.source "PG"


# instance fields
.field private final a:Landroid/view/textclassifier/TextClassifier;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/textclassifier/TextClassifier;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmkd;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lhgz;->at(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lmjm;->a:Landroid/view/textclassifier/TextClassifier;

    .line 8
    .line 9
    sget-object p0, Lmjh;->a:Lmjh;

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    new-instance p0, Lmjh;

    .line 14
    .line 15
    new-instance p2, Lmjg;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p2, p1}, Lmjg;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, p2}, Lmjh;-><init>(Lmjj;)V

    .line 25
    .line 26
    .line 27
    sput-object p0, Lmjh;->a:Lmjh;

    .line 28
    .line 29
    :cond_0
    return-void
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
.method public final a(Lmjz;)Lmka;
    .locals 4

    .line 1
    invoke-static {}, Lmjm;->e()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 5
    .line 6
    iget-object v1, p1, Lmjz;->a:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iget v2, p1, Lmjz;->b:I

    .line 9
    .line 10
    iget v3, p1, Lmjz;->c:I

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3}, Landroid/view/textclassifier/TextClassification$Request$Builder;-><init>(Ljava/lang/CharSequence;II)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p1, Lmjz;->d:Luu;

    .line 16
    .line 17
    invoke-static {v1}, Lmgb;->t(Luu;)Landroid/os/LocaleList;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/textclassifier/TextClassification$Request$Builder;->setDefaultLocales(Landroid/os/LocaleList;)Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object p1, p1, Lmjz;->e:Ljava/lang/Long;

    .line 26
    .line 27
    invoke-static {p1}, Lmgb;->u(Ljava/lang/Long;)Lj$/time/ZonedDateTime;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lj$/time/TimeConversions;->convert(Lj$/time/ZonedDateTime;)Ljava/time/ZonedDateTime;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Landroid/view/textclassifier/TextClassification$Request$Builder;->setReferenceTime(Ljava/time/ZonedDateTime;)Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/view/textclassifier/TextClassification$Request$Builder;->build()Landroid/view/textclassifier/TextClassification$Request;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object p0, p0, Lmjm;->a:Landroid/view/textclassifier/TextClassifier;

    .line 44
    .line 45
    invoke-interface {p0, p1}, Landroid/view/textclassifier/TextClassifier;->classifyText(Landroid/view/textclassifier/TextClassification$Request;)Landroid/view/textclassifier/TextClassification;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget p1, Lmka;->g:I

    .line 50
    .line 51
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Lmjy;

    .line 55
    .line 56
    invoke-direct {p1}, Lmjy;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/textclassifier/TextClassification;->getText()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0}, Lmjy;->d(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/textclassifier/TextClassification;->getId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p1, Lmjy;->a:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/textclassifier/TextClassification;->getEntityCount()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/4 v1, 0x0

    .line 77
    :goto_0
    if-ge v1, v0, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Landroid/view/textclassifier/TextClassification;->getEntity(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {p0, v2}, Landroid/view/textclassifier/TextClassification;->getConfidenceScore(Ljava/lang/String;)F

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    invoke-virtual {p1, v2, v3}, Lmjy;->c(Ljava/lang/String;F)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    invoke-virtual {p0}, Landroid/view/textclassifier/TextClassification;->getActions()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_1

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Landroid/app/RemoteAction;

    .line 112
    .line 113
    invoke-static {v0}, Landroidx/core/app/RemoteActionCompat;->b(Landroid/app/RemoteAction;)Landroidx/core/app/RemoteActionCompat;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p1, v0}, Lmjy;->b(Landroidx/core/app/RemoteActionCompat;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_1
    invoke-virtual {p1}, Lmjy;->a()Lmka;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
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

.method public final b(Lmpe;)Lmkw;
    .locals 9

    .line 1
    invoke-static {}, Lmjm;->e()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/view/textclassifier/TextLinks$Request$Builder;

    .line 5
    .line 6
    iget-object v1, p1, Lmpe;->b:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroid/view/textclassifier/TextLinks$Request$Builder;-><init>(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p1, Lmpe;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Luu;

    .line 14
    .line 15
    invoke-static {v1}, Lmgb;->t(Luu;)Landroid/os/LocaleList;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/view/textclassifier/TextLinks$Request$Builder;->setDefaultLocales(Landroid/os/LocaleList;)Landroid/view/textclassifier/TextLinks$Request$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p1, Lmpe;->d:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Lmkc;

    .line 26
    .line 27
    invoke-virtual {v1}, Lmkc;->a()Landroid/view/textclassifier/TextClassifier$EntityConfig;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Landroid/view/textclassifier/TextLinks$Request$Builder;->setEntityConfig(Landroid/view/textclassifier/TextClassifier$EntityConfig;)Landroid/view/textclassifier/TextLinks$Request$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/view/textclassifier/TextLinks$Request$Builder;->build()Landroid/view/textclassifier/TextLinks$Request;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object p0, p0, Lmjm;->a:Landroid/view/textclassifier/TextClassifier;

    .line 40
    .line 41
    invoke-interface {p0, v0}, Landroid/view/textclassifier/TextClassifier;->generateLinks(Landroid/view/textclassifier/TextLinks$Request;)Landroid/view/textclassifier/TextLinks;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget v0, Lmkw;->d:I

    .line 46
    .line 47
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Lmpe;->b:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/textclassifier/TextLinks;->getLinks()Ljava/util/Collection;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Landroid/view/textclassifier/TextLinks$TextLink;

    .line 86
    .line 87
    invoke-virtual {v1}, Landroid/view/textclassifier/TextLinks$TextLink;->getStart()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-virtual {v1}, Landroid/view/textclassifier/TextLinks$TextLink;->getEnd()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-static {v1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Landroid/view/textclassifier/TextLinks$TextLink;->getEntityCount()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    new-instance v5, Lpt;

    .line 103
    .line 104
    invoke-direct {v5, v4}, Lpt;-><init>(I)V

    .line 105
    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    :goto_1
    if-ge v6, v4, :cond_0

    .line 109
    .line 110
    invoke-virtual {v1, v6}, Landroid/view/textclassifier/TextLinks$TextLink;->getEntity(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-virtual {v1, v7}, Landroid/view/textclassifier/TextLinks$TextLink;->getConfidenceScore(Ljava/lang/String;)F

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-interface {v5, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    add-int/lit8 v6, v6, 0x1

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_0
    invoke-static {v2, v3, v5, v0}, Lmgb;->q(IILjava/util/Map;Ljava/util/ArrayList;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_1
    const/4 p0, 0x0

    .line 133
    invoke-static {p1, v0, p0}, Lmgb;->p(Ljava/lang/CharSequence;Ljava/util/ArrayList;Landroid/os/Bundle;)Lmkw;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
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

.method public final c(Lmin;)Lmio;
    .locals 4

    .line 1
    invoke-static {}, Lmjm;->e()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lmin;->a:Ljava/util/List;

    .line 5
    .line 6
    new-instance v1, Landroid/view/textclassifier/ConversationActions$Request$Builder;

    .line 7
    .line 8
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v2, Lmil;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, v3}, Lmil;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lj$/util/stream/Collectors;->toList()Lj$/util/stream/Collector;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-interface {v0, v2}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/util/List;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Landroid/view/textclassifier/ConversationActions$Request$Builder;-><init>(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p1, Lmin;->d:Ljava/util/List;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Landroid/view/textclassifier/ConversationActions$Request$Builder;->setHints(Ljava/util/List;)Landroid/view/textclassifier/ConversationActions$Request$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p1, Lmin;->e:Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/textclassifier/ConversationActions$Request$Builder;->setExtras(Landroid/os/Bundle;)Landroid/view/textclassifier/ConversationActions$Request$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p1, Lmin;->b:Lmkc;

    .line 48
    .line 49
    invoke-virtual {v1}, Lmkc;->a()Landroid/view/textclassifier/TextClassifier$EntityConfig;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/textclassifier/ConversationActions$Request$Builder;->setTypeConfig(Landroid/view/textclassifier/TextClassifier$EntityConfig;)Landroid/view/textclassifier/ConversationActions$Request$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget p1, p1, Lmin;->c:I

    .line 58
    .line 59
    if-ltz p1, :cond_0

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/textclassifier/ConversationActions$Request$Builder;->setMaxSuggestions(I)Landroid/view/textclassifier/ConversationActions$Request$Builder;

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object p0, p0, Lmjm;->a:Landroid/view/textclassifier/TextClassifier;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/textclassifier/ConversationActions$Request$Builder;->build()Landroid/view/textclassifier/ConversationActions$Request;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p0, p1}, Landroid/view/textclassifier/TextClassifier;->suggestConversationActions(Landroid/view/textclassifier/ConversationActions$Request;)Landroid/view/textclassifier/ConversationActions;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-nez p0, :cond_1

    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    return-object p0

    .line 78
    :cond_1
    invoke-virtual {p0}, Landroid/view/textclassifier/ConversationActions;->getConversationActions()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-instance v0, Lmil;

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    invoke-direct {v0, v1}, Lmil;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {}, Lj$/util/stream/Collectors;->toList()Lj$/util/stream/Collector;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/util/List;

    .line 105
    .line 106
    invoke-static {p1}, Lmio;->a(Ljava/util/List;)Lmij;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0}, Landroid/view/textclassifier/ConversationActions;->getId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    iput-object p0, p1, Lmij;->b:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {p1}, Lmij;->a()Lmio;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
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

.method public final d(Lmkx;)Lmky;
    .locals 7

    .line 1
    invoke-static {}, Lmjm;->e()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 5
    .line 6
    iget-object v1, p1, Lmkx;->a:Ljava/lang/CharSequence;

    .line 7
    .line 8
    iget v2, p1, Lmkx;->b:I

    .line 9
    .line 10
    iget v3, p1, Lmkx;->c:I

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3}, Landroid/view/textclassifier/TextSelection$Request$Builder;-><init>(Ljava/lang/CharSequence;II)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, Lmkx;->d:Luu;

    .line 16
    .line 17
    invoke-static {p1}, Lmgb;->t(Luu;)Landroid/os/LocaleList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Landroid/view/textclassifier/TextSelection$Request$Builder;->setDefaultLocales(Landroid/os/LocaleList;)Landroid/view/textclassifier/TextSelection$Request$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection$Request$Builder;->build()Landroid/view/textclassifier/TextSelection$Request;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p0, p0, Lmjm;->a:Landroid/view/textclassifier/TextClassifier;

    .line 30
    .line 31
    invoke-interface {p0, p1}, Landroid/view/textclassifier/TextClassifier;->suggestSelection(Landroid/view/textclassifier/TextSelection$Request;)Landroid/view/textclassifier/TextSelection;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/textclassifier/TextSelection;->getSelectionStartIndex()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p0}, Landroid/view/textclassifier/TextSelection;->getSelectionEndIndex()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    new-instance v2, Lpt;

    .line 47
    .line 48
    invoke-direct {v2}, Lpt;-><init>()V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    const/4 v3, 0x0

    .line 53
    if-ltz v0, :cond_0

    .line 54
    .line 55
    move v4, p1

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move v4, v3

    .line 58
    :goto_0
    invoke-static {v4}, Lhgz;->aa(Z)V

    .line 59
    .line 60
    .line 61
    if-le v1, v0, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move p1, v3

    .line 65
    :goto_1
    invoke-static {p1}, Lhgz;->aa(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroid/view/textclassifier/TextSelection;->getId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0}, Landroid/view/textclassifier/TextSelection;->getEntityCount()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    :goto_2
    if-ge v3, v4, :cond_2

    .line 77
    .line 78
    invoke-virtual {p0, v3}, Landroid/view/textclassifier/TextSelection;->getEntity(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {p0, v5}, Landroid/view/textclassifier/TextSelection;->getConfidenceScore(Ljava/lang/String;)F

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    invoke-static {v5, v6, v2}, Lmgb;->o(Ljava/lang/String;FLjava/util/Map;)V

    .line 87
    .line 88
    .line 89
    add-int/lit8 v3, v3, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    const/4 v4, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    move-object v3, p1

    .line 95
    invoke-static/range {v0 .. v5}, Lmgb;->n(IILjava/util/Map;Ljava/lang/String;Lmka;Landroid/os/Bundle;)Lmky;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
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
