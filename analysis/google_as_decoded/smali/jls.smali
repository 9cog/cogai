.class public final synthetic Ljls;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljlv;

.field public final synthetic b:Ljno;


# direct methods
.method public synthetic constructor <init>(Ljlv;Ljno;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljls;->a:Ljlv;

    .line 5
    .line 6
    iput-object p2, p0, Ljls;->b:Ljno;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljnp;

    .line 2
    .line 3
    iget-object v0, p1, Ljnp;->b:Lmoo;

    .line 4
    .line 5
    invoke-static {v0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljlu;

    .line 10
    .line 11
    iget-object v2, p0, Ljls;->b:Ljno;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v1, v2, v3}, Ljlu;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Lj$/util/stream/Stream;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget v1, Llgq;->d:I

    .line 22
    .line 23
    sget-object v1, Lled;->a:Lj$/util/stream/Collector;

    .line 24
    .line 25
    invoke-interface {v0, v1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llgq;

    .line 30
    .line 31
    iget-object p1, p1, Ljnp;->b:Lmoo;

    .line 32
    .line 33
    invoke-interface {p1}, Lmoo;->size()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {v0}, Llgq;->size()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-ne p1, v1, :cond_0

    .line 42
    .line 43
    iget-object p0, p0, Ljls;->a:Ljlv;

    .line 44
    .line 45
    sget-object p1, Ljlv;->a:Llph;

    .line 46
    .line 47
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Llpe;

    .line 52
    .line 53
    const-string v1, "deleteRequest"

    .line 54
    .line 55
    const/16 v3, 0x4a

    .line 56
    .line 57
    const-string v4, "com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackRequestState"

    .line 58
    .line 59
    const-string v5, "LanguagePackRequestState.java"

    .line 60
    .line 61
    invoke-interface {p1, v4, v1, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Llpe;

    .line 66
    .line 67
    iget-object v1, v2, Ljno;->d:Ljava/lang/String;

    .line 68
    .line 69
    const-string v2, "[%s] LP request deletion found no match. Was API invoked properly? Locale: %s"

    .line 70
    .line 71
    iget-object p0, p0, Ljlv;->b:Ljava/lang/String;

    .line 72
    .line 73
    invoke-interface {p1, v2, p0, v1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    sget-object p0, Ljnp;->a:Ljnp;

    .line 77
    .line 78
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0, v0}, Lmns;->Z(Ljava/lang/Iterable;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Ljnp;

    .line 90
    .line 91
    return-object p0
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
.end method
