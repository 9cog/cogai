.class public final synthetic Ldev;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ldfc;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldfc;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldev;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldev;->a:Ldfc;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 5

    .line 1
    iget v0, p0, Ldev;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/io/IOException;

    .line 6
    .line 7
    iget-object p0, p0, Ldev;->a:Ldfc;

    .line 8
    .line 9
    iget-object p0, p0, Ldfc;->h:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, "Failed to load Smart Reply model %s for the given locale"

    .line 18
    .line 19
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-direct {v0, p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    check-cast p1, Ljava/lang/String;

    .line 32
    .line 33
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 34
    .line 35
    iget-object p0, p0, Ldev;->a:Ldfc;

    .line 36
    .line 37
    iget-object v1, p0, Ldfc;->h:Ljava/lang/String;

    .line 38
    .line 39
    filled-new-array {p1, v0, v1}, [Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v0, "%s%s%s"

    .line 44
    .line 45
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    sget-object v0, Ldfc;->a:Llph;

    .line 50
    .line 51
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Llpe;

    .line 56
    .line 57
    const-string v1, "localInitialize"

    .line 58
    .line 59
    const/16 v2, 0xad

    .line 60
    .line 61
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/predictions/tclibimpl/PredictionsManagerImpl"

    .line 62
    .line 63
    const-string v4, "PredictionsManagerImpl.java"

    .line 64
    .line 65
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Llpe;

    .line 70
    .line 71
    const-string v1, "PredictionsManagerImpl::localInitialize() fullPath: %s"

    .line 72
    .line 73
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1}, Lgpd;->a(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-string v1, "Prediction model could not be loaded from %s"

    .line 85
    .line 86
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {v0, p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Landroid/content/res/AssetFileDescriptor;

    .line 95
    .line 96
    sget-object v0, Ldfc;->a:Llph;

    .line 97
    .line 98
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Llpe;

    .line 103
    .line 104
    const-string v1, "createTextClassifierForMultiReplyModel"

    .line 105
    .line 106
    const/16 v2, 0x107

    .line 107
    .line 108
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Llpe;

    .line 113
    .line 114
    const-string v1, "PredictionsManagerImpl::createTextClassifierForMultiReplyModel(): modelFd %s"

    .line 115
    .line 116
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lmkr;->a()Lmkp;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-static {p1}, Lmju;->b(Landroid/content/res/AssetFileDescriptor;)Lmju;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {v0, p1}, Lmkp;->c(Lmju;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Ldfc;->f:Ljava/util/Locale;

    .line 131
    .line 132
    invoke-static {p1}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v0, p1}, Lmkp;->b(Llgq;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Lmkp;->a()Lmkr;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    sget-object v0, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;->a:Llgq;

    .line 144
    .line 145
    new-instance v0, Lnzl;

    .line 146
    .line 147
    iget-object v1, p0, Ldfc;->c:Landroid/content/Context;

    .line 148
    .line 149
    const/4 v2, 0x0

    .line 150
    invoke-direct {v0, v1, v2}, Lnzl;-><init>(Ljava/lang/Object;[B)V

    .line 151
    .line 152
    .line 153
    new-instance v2, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;

    .line 154
    .line 155
    sget-object v3, Lkyi;->a:Lkyi;

    .line 156
    .line 157
    invoke-direct {v2, v1, p1, v0, v3}, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;-><init>(Landroid/content/Context;Lmkr;Lnzl;Lkzi;)V

    .line 158
    .line 159
    .line 160
    iput-object v2, p0, Ldfc;->d:Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;

    .line 161
    .line 162
    new-instance p1, Llfn;

    .line 163
    .line 164
    invoke-direct {p1}, Llfn;-><init>()V

    .line 165
    .line 166
    .line 167
    iput-object p1, p0, Ldfc;->e:Ljava/util/Queue;

    .line 168
    .line 169
    iget-object p0, p0, Ldfc;->d:Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;

    .line 170
    .line 171
    iget-object p0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/tclib/TextClassifierLibImpl;->d:Lman;

    .line 172
    .line 173
    return-object p0
    .line 174
.end method
