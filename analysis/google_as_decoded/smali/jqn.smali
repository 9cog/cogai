.class public final synthetic Ljqn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/util/Locale;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Locale;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljqn;->a:Ljava/util/Locale;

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


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Llhz;

    .line 2
    .line 3
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Ljqo;

    .line 8
    .line 9
    iget-object p0, p0, Ljqn;->a:Ljava/util/Locale;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, p0, v1}, Ljqo;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget p1, Llgq;->d:I

    .line 20
    .line 21
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llgq;

    .line 28
    .line 29
    invoke-virtual {p0}, Llgq;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const-string v0, "getMatchingPack"

    .line 34
    .line 35
    const-string v1, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl"

    .line 36
    .line 37
    const-string v2, "ModelManagerImpl.java"

    .line 38
    .line 39
    const-string v3, "ModelManagerImpl"

    .line 40
    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    sget-object p0, Ljqy;->a:Llob;

    .line 44
    .line 45
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p1, Llpi;->a:Llot;

    .line 50
    .line 51
    invoke-interface {p0, p1, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Llnz;

    .line 56
    .line 57
    const/16 p1, 0x112

    .line 58
    .line 59
    invoke-interface {p0, v1, v0, p1, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Llnz;

    .line 64
    .line 65
    const-string p1, "Client requested applicationDomain fallback with no matching pack. Ignoring request."

    .line 66
    .line 67
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    invoke-virtual {p0}, Llgq;->size()I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    const/4 v4, 0x1

    .line 80
    if-le p1, v4, :cond_1

    .line 81
    .line 82
    sget-object p1, Ljqy;->a:Llob;

    .line 83
    .line 84
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object v4, Llpi;->a:Llot;

    .line 89
    .line 90
    invoke-interface {p1, v4, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Llnz;

    .line 95
    .line 96
    const/16 v3, 0x117

    .line 97
    .line 98
    invoke-interface {p1, v1, v0, v3, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Llnz;

    .line 103
    .line 104
    const-string v0, "Client requested locale, applicationDomain and multiple matches were returned from LanguagePackChooser. This should be impossible, but proceeding with an arbitrarily-selected pack."

    .line 105
    .line 106
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_1
    const/4 p1, 0x0

    .line 110
    invoke-virtual {p0, p1}, Llgq;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    check-cast p0, Ljkw;

    .line 115
    .line 116
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    :goto_0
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
