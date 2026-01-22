.class public final synthetic Lecf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lecg;

.field public final synthetic b:Landroid/content/ClipData;


# direct methods
.method public synthetic constructor <init>(Lecg;Landroid/content/ClipData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lecf;->a:Lecg;

    .line 5
    .line 6
    iput-object p2, p0, Lecf;->b:Landroid/content/ClipData;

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
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lecf;->a:Lecg;

    .line 2
    .line 3
    iget-object v1, v0, Lecg;->b:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Landroid/view/textclassifier/TextClassificationManager;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/view/textclassifier/TextClassificationManager;

    .line 12
    .line 13
    iget-object v0, v0, Lecg;->b:Landroid/content/Context;

    .line 14
    .line 15
    new-instance v2, Landroid/view/textclassifier/TextClassificationContext$Builder;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v3, "AiAiClipboardListener"

    .line 22
    .line 23
    invoke-direct {v2, v0, v3}, Landroid/view/textclassifier/TextClassificationContext$Builder;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassificationContext$Builder;->build()Landroid/view/textclassifier/TextClassificationContext;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v1, v0}, Landroid/view/textclassifier/TextClassificationManager;->createTextClassificationSession(Landroid/view/textclassifier/TextClassificationContext;)Landroid/view/textclassifier/TextClassifier;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget-object v1, Lecg;->a:Llph;

    .line 35
    .line 36
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/16 v2, 0x30

    .line 41
    .line 42
    const-string v3, "com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipDataProcessorImpl"

    .line 43
    .line 44
    const-string v4, "process"

    .line 45
    .line 46
    const-string v5, "ClipDataProcessorImpl.java"

    .line 47
    .line 48
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Llpe;

    .line 53
    .line 54
    const-string v2, "Analyzing clipboard"

    .line 55
    .line 56
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lecf;->b:Landroid/content/ClipData;

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-lez v1, :cond_0

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {p0, v1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_0

    .line 77
    .line 78
    new-instance v2, Landroid/view/textclassifier/TextClassification$Request$Builder;

    .line 79
    .line 80
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    invoke-direct {v2, p0, v1, v6}, Landroid/view/textclassifier/TextClassification$Request$Builder;-><init>(Ljava/lang/CharSequence;II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification$Request$Builder;->build()Landroid/view/textclassifier/TextClassification$Request;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v0, v1}, Landroid/view/textclassifier/TextClassifier;->classifyText(Landroid/view/textclassifier/TextClassification$Request;)Landroid/view/textclassifier/TextClassification;

    .line 92
    .line 93
    .line 94
    new-instance v1, Landroid/view/textclassifier/TextLinks$Request$Builder;

    .line 95
    .line 96
    invoke-direct {v1, p0}, Landroid/view/textclassifier/TextLinks$Request$Builder;-><init>(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Ldyn;->a:Llhz;

    .line 100
    .line 101
    sget-object p0, Llmi;->a:Llmi;

    .line 102
    .line 103
    invoke-static {p0}, Ldyn;->a(Llhz;)Landroid/view/textclassifier/TextClassifier$EntityConfig;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {v1, p0}, Landroid/view/textclassifier/TextLinks$Request$Builder;->setEntityConfig(Landroid/view/textclassifier/TextClassifier$EntityConfig;)Landroid/view/textclassifier/TextLinks$Request$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0}, Landroid/view/textclassifier/TextLinks$Request$Builder;->build()Landroid/view/textclassifier/TextLinks$Request;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-interface {v0, p0}, Landroid/view/textclassifier/TextClassifier;->generateLinks(Landroid/view/textclassifier/TextLinks$Request;)Landroid/view/textclassifier/TextLinks;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :catchall_0
    move-exception p0

    .line 120
    goto :goto_1

    .line 121
    :catch_0
    move-exception p0

    .line 122
    :try_start_1
    sget-object v1, Lecg;->a:Llph;

    .line 123
    .line 124
    invoke-virtual {v1}, Llns;->h()Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Llpe;

    .line 129
    .line 130
    const/16 v2, 0x40

    .line 131
    .line 132
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Llpe;

    .line 137
    .line 138
    const-string v2, "Couldn\'t parse the clip data:\n%s"

    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/RuntimeException;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-interface {v1, v2, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    .line 150
    .line 151
    :cond_0
    :goto_0
    invoke-interface {v0}, Landroid/view/textclassifier/TextClassifier;->destroy()V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :goto_1
    invoke-interface {v0}, Landroid/view/textclassifier/TextClassifier;->destroy()V

    .line 156
    .line 157
    .line 158
    throw p0
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
