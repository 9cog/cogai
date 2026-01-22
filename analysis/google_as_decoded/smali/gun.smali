.class public final synthetic Lgun;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lguo;


# direct methods
.method public synthetic constructor <init>(Lguo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgun;->a:Lguo;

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
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object p0, p0, Lgun;->a:Lguo;

    .line 2
    .line 3
    iget-object p1, p0, Lguo;->x:Lgsf;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    move v2, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v2, v0

    .line 12
    :goto_0
    invoke-static {v2}, Lhgz;->T(Z)V

    .line 13
    .line 14
    .line 15
    iget v2, p1, Lgsf;->b:I

    .line 16
    .line 17
    invoke-static {v2}, Lgvo;->d(I)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object p0, p0, Lguo;->y:Lgup;

    .line 22
    .line 23
    iget-object p0, p0, Lgup;->d:Lgtt;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    move-object v0, p0

    .line 28
    check-cast v0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {p1, v0}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance v0, Lgug;

    .line 39
    .line 40
    invoke-direct {v0, v1}, Lgug;-><init>(I)V

    .line 41
    .line 42
    .line 43
    const v1, 0x7f13024b

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1, v0}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, Lguh;

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    invoke-direct {v0, p0, v1}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    const v1, 0x7f13024c

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v1, v0}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 59
    .line 60
    .line 61
    check-cast p0, Lah;

    .line 62
    .line 63
    invoke-virtual {p1, p0}, Lgsn;->aB(Lah;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    move-object v2, p0

    .line 68
    check-cast v2, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const v4, 0x7f130258

    .line 75
    .line 76
    .line 77
    const v5, 0x7f130257

    .line 78
    .line 79
    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->h()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {p1, v0}, Lgsn;->aw(Lgsf;Z)Lgsn;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    new-instance v2, Lgug;

    .line 91
    .line 92
    const/4 v3, 0x3

    .line 93
    invoke-direct {v2, v3}, Lgug;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v5, v2}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, Lgvo;->g(Lgsf;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    new-instance p1, Lguh;

    .line 106
    .line 107
    invoke-direct {p1, p0, v1}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v4, p1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    check-cast p0, Lah;

    .line 114
    .line 115
    invoke-virtual {v0, p0}, Lgsn;->aB(Lah;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_3
    iget-object v2, v2, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->u:Lgut;

    .line 120
    .line 121
    invoke-static {v2}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    new-instance v3, Lgsn;

    .line 126
    .line 127
    invoke-direct {v3}, Lgsn;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object v2, v3, Lgsn;->ae:Lj$/util/Optional;

    .line 131
    .line 132
    const v2, 0x7f0d006f

    .line 133
    .line 134
    .line 135
    invoke-static {v2, p1, v1, v1, v0}, Lgsn;->aD(ILgsf;ZZZ)Landroid/os/Bundle;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v3, v2}, Lac;->aa(Landroid/os/Bundle;)V

    .line 140
    .line 141
    .line 142
    new-instance v2, Lgug;

    .line 143
    .line 144
    invoke-direct {v2, v0}, Lgug;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3, v5, v2}, Lgsn;->aA(ILjava/util/function/Consumer;)V

    .line 148
    .line 149
    .line 150
    invoke-static {p1}, Lgvo;->g(Lgsf;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_4

    .line 155
    .line 156
    new-instance p1, Lguh;

    .line 157
    .line 158
    invoke-direct {p1, p0, v1}, Lguh;-><init>(Ljava/lang/Object;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v4, p1}, Lgsn;->az(ILjava/util/function/Consumer;)V

    .line 162
    .line 163
    .line 164
    :cond_4
    check-cast p0, Lah;

    .line 165
    .line 166
    invoke-virtual {v3, p0}, Lgsn;->aB(Lah;)V

    .line 167
    .line 168
    .line 169
    return-void
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
