.class public final synthetic Lgkw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Labm;


# instance fields
.field public final synthetic a:Lgkx;


# direct methods
.method public synthetic constructor <init>(Lgkx;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgkw;->a:Lgkx;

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
.method public final a(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lgkw;->a:Lgkx;

    .line 2
    .line 3
    check-cast p1, Licq;

    .line 4
    .line 5
    invoke-virtual {p0}, Lgkx;->e()Landroidx/preference/PreferenceScreen;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130423

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lgkx;->N(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/preference/PreferenceCategory;

    .line 21
    .line 22
    invoke-virtual {p0}, Lgkx;->e()Landroidx/preference/PreferenceScreen;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const v2, 0x7f130052

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v2}, Lgkx;->N(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Landroidx/preference/PreferenceGroup;->l(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroidx/preference/PreferenceCategory;

    .line 38
    .line 39
    iget-object v2, p1, Licq;->b:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p0}, Lac;->u()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v2, Llgq;

    .line 46
    .line 47
    const-string v4, "add-settings-downloaded-"

    .line 48
    .line 49
    invoke-static {v2, v3, v4}, Lgkx;->aD(Llgq;Landroid/content/Context;Ljava/lang/String;)Llgq;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iget-object p1, p1, Licq;->a:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-static {p1}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v3, Lgkv;

    .line 60
    .line 61
    invoke-direct {v3, p0}, Lgkv;-><init>(Lgkx;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, v3}, Lj$/util/stream/Stream;->map(Ljava/util/function/Function;)Lj$/util/stream/Stream;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    sget p1, Llgq;->d:I

    .line 69
    .line 70
    sget-object p1, Lled;->a:Lj$/util/stream/Collector;

    .line 71
    .line 72
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->collect(Lj$/util/stream/Collector;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Llgq;

    .line 77
    .line 78
    invoke-static {v0, v2}, Lgma;->b(Landroidx/preference/PreferenceCategory;Llgq;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v1, p0}, Lgma;->b(Landroidx/preference/PreferenceCategory;Llgq;)V

    .line 82
    .line 83
    .line 84
    return-void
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
.end method
