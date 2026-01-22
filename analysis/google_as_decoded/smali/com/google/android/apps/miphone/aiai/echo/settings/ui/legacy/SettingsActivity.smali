.class public final Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;
.super Lfiw;
.source "PG"


# instance fields
.field public q:Lebm;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfiw;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lfiw;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcx;->bk()Lck;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lck;->d(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const p1, 0x7f0d005a

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    const p1, 0x7f13020a

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->setTitle(I)V

    .line 24
    .line 25
    .line 26
    const p1, 0x7f0a03b9

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcx;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "findViewById(...)"

    .line 34
    .line 35
    invoke-static {p1, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->s()V

    .line 39
    .line 40
    .line 41
    const/16 v1, 0x8

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Lfiz;

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-direct {p1, p0, v1}, Lfiz;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "echo"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 63
    .line 64
    const/4 v3, 0x5

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    new-instance v4, Lfiz;

    .line 68
    .line 69
    invoke-direct {v4, p1, v0}, Lfiz;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    const/4 p1, 0x4

    .line 73
    invoke-static {v1, v3, v4, p1}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aG(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;ILoft;I)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    sget v0, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ah:I

    .line 78
    .line 79
    new-instance v0, Lfiz;

    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    invoke-direct {v0, p1, v1}, Lfiz;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    const p1, 0x7f160006

    .line 86
    .line 87
    .line 88
    invoke-static {p1, v3, v0}, Ldoz;->l(IILoft;)Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :goto_0
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    new-instance p1, Ld;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Ld;-><init>(Lbd;)V

    .line 99
    .line 100
    .line 101
    const p0, 0x7f0a0130

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p0, v1, v2}, Lbp;->s(ILac;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Lbp;->i()V

    .line 108
    .line 109
    .line 110
    return-void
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

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x102002c

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->finish()V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    invoke-super {p0, p1}, Lfiw;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
    .line 25
.end method

.method public final s()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/echo/settings/ui/legacy/SettingsActivity;->q:Lebm;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string p0, "buildInfo"

    .line 7
    .line 8
    invoke-static {p0}, Logo;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
