.class public final Lgkz;
.super Lglc;
.source "PG"


# static fields
.field private static final ag:Llph;


# instance fields
.field public ae:Lmar;

.field public af:Loan;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "DLangDialogFrag"

    .line 2
    .line 3
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lgkz;->ag:Llph;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lglc;-><init>()V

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

.method public static aB(Ljava/lang/String;)Lgkz;
    .locals 5

    .line 1
    sget-object v0, Lgkz;->ag:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "create"

    .line 10
    .line 11
    const/16 v2, 0x27

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment"

    .line 14
    .line 15
    const-string v4, "DownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "DownloadedLanguageDialogFragment constructor"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lgkz;

    .line 29
    .line 30
    invoke-direct {v0}, Lgkz;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v1, Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "key"

    .line 39
    .line 40
    invoke-virtual {v1, v2, p0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lac;->aa(Landroid/os/Bundle;)V

    .line 44
    .line 45
    .line 46
    return-object v0
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method private final aE()Lglx;
    .locals 4

    .line 1
    new-instance v0, Lacj;

    .line 2
    .line 3
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lglu;

    .line 8
    .line 9
    iget-object v3, p0, Lgkz;->af:Loan;

    .line 10
    .line 11
    iget-object p0, p0, Lgkz;->ae:Lmar;

    .line 12
    .line 13
    invoke-direct {v2, v3, p0}, Lglu;-><init>(Loan;Lmar;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Lacj;-><init>(Lack;Lacg;)V

    .line 17
    .line 18
    .line 19
    const-class p0, Lglx;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lglx;

    .line 26
    .line 27
    return-object p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private final aF(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V
    .locals 6

    .line 1
    sget-object v0, Lgkz;->ag:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x6f

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment"

    .line 12
    .line 13
    const-string v4, "onDownloadButtonClick"

    .line 14
    .line 15
    const-string v5, "DownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "#onClick starting LP download"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 29
    .line 30
    iget-object v1, v1, Lgly;->c:Lj$/util/Optional;

    .line 31
    .line 32
    invoke-virtual {v1}, Lj$/util/Optional;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Llpe;

    .line 43
    .line 44
    const/16 v1, 0x71

    .line 45
    .line 46
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Llpe;

    .line 51
    .line 52
    const-string v1, "LP download requested on preference with no downloadable pack! The UI should not allow the user to do this."

    .line 53
    .line 54
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-direct {p0}, Lgkz;->aE()Lglx;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 62
    .line 63
    iget-object v1, v1, Lgly;->c:Lj$/util/Optional;

    .line 64
    .line 65
    invoke-virtual {v1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lgkk;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lglx;->b(Lgkk;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lac;->u()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0}, Lgkb;->j(Landroid/content/Context;)Lako;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p1, p0}, Landroidx/preference/Preference;->H(Landroid/graphics/drawable/Drawable;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 86
    .line 87
    const/4 p1, 0x1

    .line 88
    iput-boolean p1, p0, Lgly;->a:Z

    .line 89
    .line 90
    return-void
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

.method private final aG(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V
    .locals 6

    .line 1
    sget-object v0, Lgkz;->ag:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x7b

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment"

    .line 12
    .line 13
    const-string v4, "onUninstallButtonClick"

    .line 14
    .line 15
    const-string v5, "DownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "#onClick starting LP uninstall"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 29
    .line 30
    iget-object v1, v1, Lgly;->b:Lgkk;

    .line 31
    .line 32
    iget-boolean v1, v1, Lgkk;->g:Z

    .line 33
    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Llpe;

    .line 41
    .line 42
    const/16 v1, 0x7d

    .line 43
    .line 44
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Llpe;

    .line 49
    .line 50
    const-string v1, "LP uninstall requested on preference that is not uninstallable! The UI should not allow the user to do this."

    .line 51
    .line 52
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-direct {p0}, Lgkz;->aE()Lglx;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    iget-object p1, p1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 60
    .line 61
    iget-object p1, p1, Lgly;->b:Lgkk;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lglx;->d(Lgkk;)V

    .line 64
    .line 65
    .line 66
    return-void
    .line 67
    .line 68
    .line 69
.end method

.method private static aH(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 2
    .line 3
    iget-object p0, p0, Lgly;->b:Lgkk;

    .line 4
    .line 5
    iget-boolean p0, p0, Lgkk;->g:Z

    .line 6
    .line 7
    return p0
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

.method private static aI(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 2
    .line 3
    invoke-virtual {p0}, Lgly;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x1

    .line 13
    return p0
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

.method private static aJ(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 2
    .line 3
    iget-object v0, v0, Lgly;->c:Lj$/util/Optional;

    .line 4
    .line 5
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 12
    .line 13
    invoke-virtual {p0}, Lgly;->a()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x2

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
    .line 24
    .line 25
.end method


# virtual methods
.method public final aP(Lct;)V
    .locals 17

    .line 1
    sget-object v0, Lgkz;->ag:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x34

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment"

    .line 12
    .line 13
    const-string v4, "onPrepareDialogBuilder"

    .line 14
    .line 15
    const-string v5, "DownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "#onPrepareDialogBuilder"

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual/range {p0 .. p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 33
    .line 34
    invoke-static {v1}, Lgkz;->aI(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const v6, 0x7f130071

    .line 39
    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Llpe;

    .line 48
    .line 49
    const/16 v1, 0x39

    .line 50
    .line 51
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Llpe;

    .line 56
    .line 57
    const-string v1, "#onPrepareDialogBuilder download-pending dialog"

    .line 58
    .line 59
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual/range {p0 .. p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 67
    .line 68
    invoke-virtual/range {p0 .. p0}, Lac;->u()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 73
    .line 74
    iget-object v2, v0, Lgly;->b:Lgkk;

    .line 75
    .line 76
    iget-object v2, v2, Lgkk;->e:Ljava/lang/String;

    .line 77
    .line 78
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const v3, 0x7f130318

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v3, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    iget-object v2, v0, Lgly;->b:Lgkk;

    .line 90
    .line 91
    iget-object v2, v2, Lgkk;->e:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v0, v0, Lgly;->c:Lj$/util/Optional;

    .line 94
    .line 95
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lgkk;

    .line 100
    .line 101
    invoke-static {v1, v0}, Lgkb;->k(Landroid/content/Context;Lgkk;)Lj$/util/Optional;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const v2, 0x7f130317

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    const v0, 0x7f130396

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v11

    .line 123
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v12

    .line 127
    move-object/from16 v7, p1

    .line 128
    .line 129
    move-object/from16 v8, p0

    .line 130
    .line 131
    invoke-static/range {v7 .. v12}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_0
    invoke-static {v1}, Lgkz;->aJ(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    const v7, 0x7f130410

    .line 140
    .line 141
    .line 142
    const v8, 0x7f130031

    .line 143
    .line 144
    .line 145
    const v9, 0x7f130030

    .line 146
    .line 147
    .line 148
    const v10, 0x7f130032

    .line 149
    .line 150
    .line 151
    if-eqz v2, :cond_2

    .line 152
    .line 153
    invoke-static {v1}, Lgkz;->aH(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-nez v2, :cond_1

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_1
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Llpe;

    .line 165
    .line 166
    const/16 v1, 0x3c

    .line 167
    .line 168
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Llpe;

    .line 173
    .line 174
    const-string v1, "#onPrepareDialogBuilder three-button dialog"

    .line 175
    .line 176
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual/range {p0 .. p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 184
    .line 185
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 186
    .line 187
    invoke-virtual/range {p0 .. p0}, Lac;->u()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    iget-object v2, v0, Lgly;->b:Lgkk;

    .line 192
    .line 193
    iget-object v2, v2, Lgkk;->e:Ljava/lang/String;

    .line 194
    .line 195
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v1, v10, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    iget-object v0, v0, Lgly;->c:Lj$/util/Optional;

    .line 204
    .line 205
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Lgkk;

    .line 210
    .line 211
    invoke-static {v1, v0}, Lgkb;->k(Landroid/content/Context;Lgkk;)Lj$/util/Optional;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-virtual {v1, v9, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v14

    .line 223
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v15

    .line 227
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v16

    .line 231
    move-object/from16 v11, p1

    .line 232
    .line 233
    move-object/from16 v12, p0

    .line 234
    .line 235
    invoke-static/range {v11 .. v16}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    move-object/from16 v2, p1

    .line 239
    .line 240
    iget-object v0, v2, Lct;->a:Lcp;

    .line 241
    .line 242
    iget-object v1, v0, Lcp;->a:Landroid/content/Context;

    .line 243
    .line 244
    invoke-virtual {v1, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    iput-object v1, v0, Lcp;->k:Ljava/lang/CharSequence;

    .line 249
    .line 250
    move-object/from16 v11, p0

    .line 251
    .line 252
    iput-object v11, v0, Lcp;->l:Landroid/content/DialogInterface$OnClickListener;

    .line 253
    .line 254
    return-void

    .line 255
    :cond_2
    :goto_0
    move-object/from16 v11, p0

    .line 256
    .line 257
    move-object/from16 v2, p1

    .line 258
    .line 259
    invoke-static {v1}, Lgkz;->aJ(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 260
    .line 261
    .line 262
    move-result v12

    .line 263
    if-eqz v12, :cond_3

    .line 264
    .line 265
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Llpe;

    .line 270
    .line 271
    const/16 v1, 0x3f

    .line 272
    .line 273
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    check-cast v0, Llpe;

    .line 278
    .line 279
    const-string v1, "#onPrepareDialogBuilder download-only dialog"

    .line 280
    .line 281
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual/range {p0 .. p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 289
    .line 290
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 291
    .line 292
    invoke-virtual/range {p0 .. p0}, Lac;->u()Landroid/content/Context;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    iget-object v3, v0, Lgly;->b:Lgkk;

    .line 297
    .line 298
    iget-object v3, v3, Lgkk;->e:Ljava/lang/String;

    .line 299
    .line 300
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    invoke-virtual {v1, v10, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    iget-object v0, v0, Lgly;->c:Lj$/util/Optional;

    .line 309
    .line 310
    invoke-virtual {v0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    check-cast v0, Lgkk;

    .line 315
    .line 316
    invoke-static {v1, v0}, Lgkb;->k(Landroid/content/Context;Lgkk;)Lj$/util/Optional;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v1, v9, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    move-object/from16 v0, p1

    .line 337
    .line 338
    move-object/from16 v1, p0

    .line 339
    .line 340
    move-object v2, v3

    .line 341
    move-object v3, v4

    .line 342
    move-object v4, v5

    .line 343
    move-object v5, v6

    .line 344
    invoke-static/range {v0 .. v5}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    return-void

    .line 348
    :cond_3
    invoke-static {v1}, Lgkz;->aH(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    if-eqz v1, :cond_4

    .line 353
    .line 354
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    check-cast v0, Llpe;

    .line 359
    .line 360
    const/16 v1, 0x42

    .line 361
    .line 362
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    check-cast v0, Llpe;

    .line 367
    .line 368
    const-string v1, "#onPrepareDialogBuilder uninstall-only dialog"

    .line 369
    .line 370
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual/range {p0 .. p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 378
    .line 379
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 380
    .line 381
    invoke-virtual/range {p0 .. p0}, Lac;->u()Landroid/content/Context;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    iget-object v0, v0, Lgly;->b:Lgkk;

    .line 386
    .line 387
    iget-object v0, v0, Lgkk;->e:Ljava/lang/String;

    .line 388
    .line 389
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    const v3, 0x7f130411

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v3, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    const v0, 0x7f13040f

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    move-object/from16 v0, p1

    .line 416
    .line 417
    move-object/from16 v1, p0

    .line 418
    .line 419
    move-object v2, v3

    .line 420
    move-object v3, v4

    .line 421
    move-object v4, v5

    .line 422
    move-object v5, v6

    .line 423
    invoke-static/range {v0 .. v5}, Lgkb;->m(Lct;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    return-void

    .line 427
    :cond_4
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    check-cast v0, Llpe;

    .line 432
    .line 433
    const/16 v1, 0x45

    .line 434
    .line 435
    invoke-interface {v0, v3, v4, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    check-cast v0, Llpe;

    .line 440
    .line 441
    const-string v1, "DownloadedLanguageDialogPreference cannot be mutated. This preference should be greyed out."

    .line 442
    .line 443
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    return-void
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final ax(Z)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 7

    .line 1
    sget-object p1, Lgkz;->ag:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/16 v1, 0x4d

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogFragment"

    .line 12
    .line 13
    const-string v3, "onClick"

    .line 14
    .line 15
    const-string v4, "DownloadedLanguageDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "#onClick: %d"

    .line 24
    .line 25
    invoke-interface {v0, v1, p2}, Llpe;->t(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Laeg;->aA()Landroidx/preference/DialogPreference;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;

    .line 33
    .line 34
    invoke-static {v0}, Lgkz;->aJ(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v5, -0x1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-static {v0}, Lgkz;->aH(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    invoke-static {v0}, Lgkz;->aI(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_1

    .line 52
    .line 53
    invoke-virtual {p1}, Llns;->b()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Llpe;

    .line 58
    .line 59
    const/16 v1, 0x53

    .line 60
    .line 61
    invoke-interface {p1, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Llpe;

    .line 66
    .line 67
    const-string v1, "#onClick running for three-button dialog."

    .line 68
    .line 69
    invoke-interface {p1, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    if-ne p2, v5, :cond_0

    .line 73
    .line 74
    invoke-direct {p0, v0}, Lgkz;->aF(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_0
    const/4 p1, -0x2

    .line 79
    if-ne p2, p1, :cond_5

    .line 80
    .line 81
    invoke-direct {p0, v0}, Lgkz;->aG(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    invoke-virtual {p1}, Llns;->b()Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Llpe;

    .line 90
    .line 91
    const/16 v6, 0x5c

    .line 92
    .line 93
    invoke-interface {v1, v2, v3, v6, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Llpe;

    .line 98
    .line 99
    const-string v6, "#onClick running for two-button dialog."

    .line 100
    .line 101
    invoke-interface {v1, v6}, Llpe;->s(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    if-ne p2, v5, :cond_5

    .line 105
    .line 106
    invoke-static {v0}, Lgkz;->aI(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_2

    .line 111
    .line 112
    invoke-direct {p0, v0}, Lgkz;->aG(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_2
    invoke-static {v0}, Lgkz;->aJ(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_3

    .line 121
    .line 122
    invoke-direct {p0, v0}, Lgkz;->aF(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_3
    invoke-static {v0}, Lgkz;->aH(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_4

    .line 131
    .line 132
    invoke-direct {p0, v0}, Lgkz;->aG(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_4
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    check-cast p0, Llpe;

    .line 141
    .line 142
    const/16 p1, 0x68

    .line 143
    .line 144
    invoke-interface {p0, v2, v3, p1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Llpe;

    .line 149
    .line 150
    const-string p1, "DownloadedLanguageDialogPreference cannot be mutated. It should be impossible for #onClick to have been triggered."

    .line 151
    .line 152
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_5
    return-void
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
