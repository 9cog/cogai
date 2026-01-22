.class public final synthetic Lkdz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkcp;


# instance fields
.field public final synthetic a:Lkeh;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lkeh;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkdz;->a:Lkeh;

    .line 5
    .line 6
    iput-object p2, p0, Lkdz;->b:Ljava/lang/String;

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
.method public final a()V
    .locals 8

    .line 1
    new-instance v0, Lkcs;

    .line 2
    .line 3
    invoke-direct {v0}, Lkcs;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lkdz;->a:Lkeh;

    .line 7
    .line 8
    iget-object v2, v1, Lkeh;->e:Landroid/app/Activity;

    .line 9
    .line 10
    instance-of v3, v2, Lah;

    .line 11
    .line 12
    iget-object p0, p0, Lkdz;->b:Ljava/lang/String;

    .line 13
    .line 14
    const-string v4, "EXTRA_PSD_BUNDLE"

    .line 15
    .line 16
    const-string v5, "EXTRA_ACCOUNT_NAME"

    .line 17
    .line 18
    const/4 v6, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    check-cast v2, Lah;

    .line 22
    .line 23
    invoke-virtual {v2}, Lah;->bj()Lbd;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Lcom/google/android/libraries/surveys/internal/view/SystemInfoDialogFragment;

    .line 28
    .line 29
    invoke-direct {v3}, Lcom/google/android/libraries/surveys/internal/view/SystemInfoDialogFragment;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v7, Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-direct {v7, v6}, Landroid/os/Bundle;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7, v5, p0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, v1, Lkeh;->c:Lkbo;

    .line 41
    .line 42
    iget-object p0, p0, Lkbo;->c:Lmwr;

    .line 43
    .line 44
    invoke-static {p0}, Lkcu;->b(Lmwr;)Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v7, v4, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v7}, Lac;->aa(Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    const-string p0, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment"

    .line 55
    .line 56
    invoke-virtual {v3, v2, p0}, Lw;->o(Lbd;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Lbd;->aa()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v2}, Landroid/app/Activity;->getFragmentManager()Landroid/app/FragmentManager;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Landroid/app/FragmentManager;->beginTransaction()Landroid/app/FragmentTransaction;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    new-instance v3, Lcom/google/android/libraries/surveys/internal/view/PlatformSystemInfoDialogFragment;

    .line 72
    .line 73
    invoke-direct {v3}, Lcom/google/android/libraries/surveys/internal/view/PlatformSystemInfoDialogFragment;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v7, Landroid/os/Bundle;

    .line 77
    .line 78
    invoke-direct {v7, v6}, Landroid/os/Bundle;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, v5, p0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, v1, Lkeh;->c:Lkbo;

    .line 85
    .line 86
    iget-object p0, p0, Lkbo;->c:Lmwr;

    .line 87
    .line 88
    invoke-static {p0}, Lkcu;->b(Lmwr;)Landroid/os/Bundle;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {v7, v4, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v7}, Landroid/app/DialogFragment;->setArguments(Landroid/os/Bundle;)V

    .line 96
    .line 97
    .line 98
    const-string p0, "com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment"

    .line 99
    .line 100
    invoke-virtual {v2, v3, p0}, Landroid/app/FragmentTransaction;->add(Landroid/app/Fragment;Ljava/lang/String;)Landroid/app/FragmentTransaction;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Landroid/app/FragmentTransaction;->commitAllowingStateLoss()I

    .line 104
    .line 105
    .line 106
    :goto_0
    iget-object p0, v1, Lkeh;->d:Landroid/content/Context;

    .line 107
    .line 108
    invoke-static {v0, p0}, Lkgj;->g(Lkcs;Landroid/content/Context;)V

    .line 109
    .line 110
    .line 111
    return-void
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
.end method
