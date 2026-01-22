.class public final synthetic Ljrh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Ljri;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljri;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljrh;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljrh;->a:Ljri;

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
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 5

    .line 1
    iget p1, p0, Ljrh;->b:I

    .line 2
    .line 3
    const-string p2, "onCreateDialog"

    .line 4
    .line 5
    const-string v0, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadDialogFragment"

    .line 6
    .line 7
    const-string v1, "DownloadDialogFragment.java"

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    sget-object p1, Ljri;->ae:Llob;

    .line 12
    .line 13
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Llnz;

    .line 18
    .line 19
    const/16 v2, 0x38

    .line 20
    .line 21
    invoke-interface {p1, v0, p2, v2, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Llnz;

    .line 26
    .line 27
    const-string p2, "Download button pressed"

    .line 28
    .line 29
    invoke-interface {p1, p2}, Llnz;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Ljrh;->a:Ljri;

    .line 33
    .line 34
    iget-object p0, p0, Ljri;->af:Landroid/app/Activity;

    .line 35
    .line 36
    check-cast p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;

    .line 37
    .line 38
    sget-object p1, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->p:Llob;

    .line 39
    .line 40
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Llnz;

    .line 45
    .line 46
    const-string p2, "onDownloadClicked"

    .line 47
    .line 48
    const/16 v0, 0x50

    .line 49
    .line 50
    const-string v1, "com/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity"

    .line 51
    .line 52
    const-string v2, "DownloadActivity.java"

    .line 53
    .line 54
    invoke-interface {p1, v1, p2, v0, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Llnz;

    .line 59
    .line 60
    const-string p2, "#onDownloadClicked"

    .line 61
    .line 62
    invoke-interface {p1, p2}, Llnz;->s(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget-object p1, Ljru;->a:Ljru;

    .line 66
    .line 67
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-wide v0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->r:J

    .line 72
    .line 73
    iget-object p2, p1, Lmns;->b:Lmnz;

    .line 74
    .line 75
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-nez p2, :cond_0

    .line 80
    .line 81
    invoke-virtual {p1}, Lmns;->o()V

    .line 82
    .line 83
    .line 84
    :cond_0
    iget-object p2, p1, Lmns;->b:Lmnz;

    .line 85
    .line 86
    move-object v2, p2

    .line 87
    check-cast v2, Ljru;

    .line 88
    .line 89
    iget v3, v2, Ljru;->b:I

    .line 90
    .line 91
    const/4 v4, 0x1

    .line 92
    or-int/2addr v3, v4

    .line 93
    iput v3, v2, Ljru;->b:I

    .line 94
    .line 95
    iput-wide v0, v2, Ljru;->c:J

    .line 96
    .line 97
    invoke-virtual {p2}, Lmnz;->isMutable()Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-nez p2, :cond_1

    .line 102
    .line 103
    invoke-virtual {p1}, Lmns;->o()V

    .line 104
    .line 105
    .line 106
    :cond_1
    iget-object p2, p1, Lmns;->b:Lmnz;

    .line 107
    .line 108
    check-cast p2, Ljru;

    .line 109
    .line 110
    iput v4, p2, Ljru;->d:I

    .line 111
    .line 112
    iget v0, p2, Ljru;->b:I

    .line 113
    .line 114
    or-int/lit8 v0, v0, 0x2

    .line 115
    .line 116
    iput v0, p2, Ljru;->b:I

    .line 117
    .line 118
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Ljru;

    .line 123
    .line 124
    iget-object p2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->s:Loan;

    .line 125
    .line 126
    invoke-virtual {p2, p1}, Loan;->b(Ljru;)Lman;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    new-instance v0, Ljrg;

    .line 131
    .line 132
    invoke-direct {v0}, Ljrg;-><init>()V

    .line 133
    .line 134
    .line 135
    iget-object v1, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->q:Lmar;

    .line 136
    .line 137
    invoke-static {p2, v0, v1}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    iget-object v0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->t:Lnzn;

    .line 142
    .line 143
    new-instance v1, Lbdy;

    .line 144
    .line 145
    const/4 v2, 0x0

    .line 146
    invoke-direct {v1, p2, v2}, Lbdy;-><init>(Ljava/lang/Object;[B)V

    .line 147
    .line 148
    .line 149
    iget-object p0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->u:Lpac;

    .line 150
    .line 151
    new-instance p2, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;

    .line 152
    .line 153
    invoke-direct {p2, v2, p1}, Lcom/google/protobuf/contrib/android/ProtoParsers$InternalDontUse;-><init>([BLmpk;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1, p0, p2}, Lnzn;->ad(Lbdy;Lpac;Landroid/os/Parcelable;)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_2
    sget-object p1, Ljri;->ae:Llob;

    .line 161
    .line 162
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Llnz;

    .line 167
    .line 168
    const/16 v2, 0x3f

    .line 169
    .line 170
    invoke-interface {p1, v0, p2, v2, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    check-cast p1, Llnz;

    .line 175
    .line 176
    const-string p2, "Cancel button pressed"

    .line 177
    .line 178
    invoke-interface {p1, p2}, Llnz;->s(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    iget-object p0, p0, Ljrh;->a:Ljri;

    .line 182
    .line 183
    iget-object p0, p0, Ljri;->af:Landroid/app/Activity;

    .line 184
    .line 185
    check-cast p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/DownloadActivity;->r()V

    .line 188
    .line 189
    .line 190
    return-void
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
