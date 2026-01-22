.class public final synthetic Ljow;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Ljpb;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljpb;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljow;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljow;->a:Ljpb;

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
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 1

    .line 1
    iget v0, p0, Ljow;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Ljow;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator"

    .line 4
    .line 5
    const-string v2, "ZipfileLanguagePackPopulator.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljkw;

    .line 10
    .line 11
    iget-object v0, p1, Ljkw;->a:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget p1, p1, Ljkw;->b:I

    .line 18
    .line 19
    invoke-static {v0, p1}, Ljor;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Ljpb;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llpe;

    .line 30
    .line 31
    const-string v3, "scheduleLanguagePackDeletion"

    .line 32
    .line 33
    const/16 v4, 0x171

    .line 34
    .line 35
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Llpe;

    .line 40
    .line 41
    const-string v1, "MDD.removeFileGroup(%s)"

    .line 42
    .line 43
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Ljow;->a:Ljpb;

    .line 47
    .line 48
    iget-object p0, p0, Ljpb;->f:Lnco;

    .line 49
    .line 50
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lhwb;

    .line 55
    .line 56
    invoke-static {}, Lhxl;->a()Lhxk;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, p1}, Lhxk;->b(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lhxk;->a()Lhxl;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p0, p1}, Lhwb;->g(Lhxl;)Lman;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_0
    check-cast p1, Ljkw;

    .line 73
    .line 74
    sget-object v0, Ljpb;->a:Llph;

    .line 75
    .line 76
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Llpe;

    .line 81
    .line 82
    const/16 v3, 0xae

    .line 83
    .line 84
    const-string v4, "updateLanguagePackFileGroup"

    .line 85
    .line 86
    invoke-interface {v0, v1, v4, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Llpe;

    .line 91
    .line 92
    const-string v3, "#updateLanguagePackFileGroup: %s"

    .line 93
    .line 94
    invoke-interface {v0, v3, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget v0, p1, Ljkw;->h:I

    .line 98
    .line 99
    const/4 v3, 0x2

    .line 100
    const/4 v5, 0x0

    .line 101
    if-eq v0, v3, :cond_2

    .line 102
    .line 103
    iget-object v0, p1, Ljkw;->f:Lkzi;

    .line 104
    .line 105
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    sget-object p0, Ljpb;->a:Llph;

    .line 113
    .line 114
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    check-cast p0, Llpe;

    .line 119
    .line 120
    const/16 v0, 0xb1

    .line 121
    .line 122
    invoke-interface {p0, v1, v4, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Llpe;

    .line 127
    .line 128
    const-string v0, "LanguagePack descriptor does not seem to describe a downloadable zipfile! Skipping download attempt: %s"

    .line 129
    .line 130
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    goto :goto_1

    .line 142
    :cond_2
    :goto_0
    iget-object p0, p0, Ljow;->a:Ljpb;

    .line 143
    .line 144
    iget-object v0, p0, Ljpb;->d:Ljky;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljky;->a()Lman;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    new-instance v1, Ljos;

    .line 151
    .line 152
    invoke-direct {v1, p0, p1}, Ljos;-><init>(Ljpb;Ljkw;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Ljpb;->e:Lmaq;

    .line 156
    .line 157
    invoke-static {v0, v1, v2}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    new-instance v1, Ljoy;

    .line 162
    .line 163
    invoke-direct {v1, p1, v5}, Ljoy;-><init>(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    iget-object p0, p0, Ljpb;->e:Lmaq;

    .line 167
    .line 168
    invoke-static {v0, v1, p0}, Lknj;->E(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 169
    .line 170
    .line 171
    move-object p0, v0

    .line 172
    :goto_1
    return-object p0
    .line 173
    .line 174
.end method

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 1

    .line 1
    iget v0, p0, Ljow;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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
