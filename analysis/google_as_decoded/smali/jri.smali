.class public final Ljri;
.super Lw;
.source "PG"


# static fields
.field public static final ae:Llob;


# instance fields
.field public af:Landroid/app/Activity;

.field private ag:Ljava/lang/String;

.field private ah:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljri;->ae:Llob;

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
    invoke-direct {p0}, Lw;-><init>()V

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
.method public final H(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    sget-object p0, Ljri;->ae:Llob;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llnz;

    .line 8
    .line 9
    const-string p3, "onCreateView"

    .line 10
    .line 11
    const/16 v0, 0x4b

    .line 12
    .line 13
    const-string v1, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment"

    .line 14
    .line 15
    const-string v2, "DownloadDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p3, v0, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llnz;

    .line 22
    .line 23
    const-string p3, "#onCreateView"

    .line 24
    .line 25
    invoke-interface {p0, p3}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const p0, 0x7f0d0056

    .line 29
    .line 30
    .line 31
    const/4 p3, 0x0

    .line 32
    invoke-virtual {p1, p0, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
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
.end method

.method public final a(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 3

    .line 1
    new-instance p1, Lkjr;

    .line 2
    .line 3
    iget-object v0, p0, Ljri;->af:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lkjr;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ljri;->af:Landroid/app/Activity;

    .line 9
    .line 10
    iget-object v1, p0, Ljri;->ag:Ljava/lang/String;

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f130174

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Landroid/app/Activity;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Lkjr;->p(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Ljri;->af:Landroid/app/Activity;

    .line 27
    .line 28
    iget-wide v1, p0, Ljri;->ah:J

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const v2, 0x7f130170

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2, v1}, Landroid/app/Activity;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lkjr;->m(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljrh;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-direct {v0, p0, v1}, Ljrh;-><init>(Ljri;I)V

    .line 52
    .line 53
    .line 54
    const v2, 0x7f130173

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v2, v0}, Lkjr;->o(ILandroid/content/DialogInterface$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, Ljrh;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-direct {v0, p0, v2}, Ljrh;-><init>(Ljri;I)V

    .line 64
    .line 65
    .line 66
    const p0, 0x7f130163

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, p0, v0}, Lkjr;->n(ILandroid/content/DialogInterface$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Lct;->b()Lcu;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 77
    .line 78
    .line 79
    return-object p0
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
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

.method public final g(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lw;->g(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lac;->D()Lah;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Ljri;->af:Landroid/app/Activity;

    .line 9
    .line 10
    iget-object p1, p0, Lac;->l:Landroid/os/Bundle;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Ljri;->ae:Llob;

    .line 15
    .line 16
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Llnz;

    .line 21
    .line 22
    const-string v0, "onCreate"

    .line 23
    .line 24
    const/16 v1, 0x26

    .line 25
    .line 26
    const-string v2, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment"

    .line 27
    .line 28
    const-string v3, "DownloadDialogFragment.java"

    .line 29
    .line 30
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Llnz;

    .line 35
    .line 36
    const-string v0, "Missing arguments"

    .line 37
    .line 38
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Ljri;->af:Landroid/app/Activity;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    const-string v0, "com.google.recognition.extra.DISPLAY_NAME"

    .line 48
    .line 49
    const-string v1, ""

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Ljri;->ag:Ljava/lang/String;

    .line 56
    .line 57
    const-string v0, "com.google.recognition.extra.DOWNLOAD_SIZE"

    .line 58
    .line 59
    const-wide/16 v1, 0x0

    .line 60
    .line 61
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Bundle;->getLong(Ljava/lang/String;J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    iput-wide v0, p0, Ljri;->ah:J

    .line 66
    .line 67
    return-void
    .line 68
    .line 69
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 4

    .line 1
    sget-object p1, Ljri;->ae:Llob;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llnz;

    .line 8
    .line 9
    const-string v0, "onCancel"

    .line 10
    .line 11
    const/16 v1, 0x51

    .line 12
    .line 13
    const-string v2, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment"

    .line 14
    .line 15
    const-string v3, "DownloadDialogFragment.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llnz;

    .line 22
    .line 23
    const-string v0, "#onCancel"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Ljri;->af:Landroid/app/Activity;

    .line 29
    .line 30
    check-cast p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->r()V

    .line 33
    .line 34
    .line 35
    return-void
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
