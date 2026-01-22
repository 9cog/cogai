.class public final Lgup;
.super Lkp;
.source "PG"


# instance fields
.field public final d:Lgtt;

.field public final e:Z

.field public final f:Ljava/util/List;


# direct methods
.method public constructor <init>(Lgtt;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lkp;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lgup;->f:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lgup;->d:Lgtt;

    .line 12
    .line 13
    iput-boolean p2, p0, Lgup;->e:Z

    .line 14
    .line 15
    return-void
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

.method private final f(I)Lgsf;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lgup;->f:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ge p1, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    :cond_0
    invoke-static {v0}, Lhgz;->T(Z)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lgup;->f:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lgsf;

    .line 23
    .line 24
    return-object p0
    .line 25
.end method


# virtual methods
.method public final b()I
    .locals 0

    .line 1
    iget-object p0, p0, Lgup;->f:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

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
.end method

.method public final ba(I)I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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

.method public final e(Landroid/view/ViewGroup;I)Llk;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const v0, 0x7f0d0075

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance p2, Lguo;

    .line 20
    .line 21
    invoke-direct {p2, p0, p1}, Lguo;-><init>(Lgup;Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    return-object p2

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string p1, "there is no type that matches the type "

    .line 28
    .line 29
    const-string v0, " + make sure your using types correctly"

    .line 30
    .line 31
    invoke-static {p2, p1, v0}, La;->ar(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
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

.method public final h(Llk;I)V
    .locals 8

    .line 1
    invoke-direct {p0, p2}, Lgup;->f(I)Lgsf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move v0, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v2

    .line 12
    :goto_0
    invoke-static {v0}, Lhgz;->T(Z)V

    .line 13
    .line 14
    .line 15
    check-cast p1, Lguo;

    .line 16
    .line 17
    invoke-direct {p0, p2}, Lgup;->f(I)Lgsf;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget p2, Lguo;->z:I

    .line 22
    .line 23
    iput-object p0, p1, Lguo;->x:Lgsf;

    .line 24
    .line 25
    iget-object p2, p0, Lgsf;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p2}, Lgvo;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iget-object v0, p1, Lguo;->s:Landroid/widget/TextView;

    .line 32
    .line 33
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p1, Lguo;->y:Lgup;

    .line 37
    .line 38
    iget-boolean v0, v0, Lgup;->e:Z

    .line 39
    .line 40
    const/4 v3, 0x2

    .line 41
    const/16 v4, 0x8

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p1, Lguo;->t:Landroid/widget/TextView;

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_1
    iget-object v0, p1, Lguo;->t:Landroid/widget/TextView;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p1, Lguo;->t:Landroid/widget/TextView;

    .line 57
    .line 58
    iget-boolean v5, p0, Lgsf;->e:Z

    .line 59
    .line 60
    const v6, 0x7f130300

    .line 61
    .line 62
    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    iget v5, p0, Lgsf;->d:I

    .line 67
    .line 68
    const v7, 0x7f13002e

    .line 69
    .line 70
    .line 71
    if-eqz v5, :cond_4

    .line 72
    .line 73
    if-eq v5, v1, :cond_3

    .line 74
    .line 75
    if-eq v5, v3, :cond_5

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const v6, 0x7f130045

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    :goto_1
    move v6, v7

    .line 83
    :cond_5
    :goto_2
    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(I)V

    .line 84
    .line 85
    .line 86
    :goto_3
    iget v0, p0, Lgsf;->b:I

    .line 87
    .line 88
    invoke-static {v0}, Lgvo;->d(I)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    iget-object v0, p1, Lguo;->w:Landroid/widget/ProgressBar;

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 100
    .line 101
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 102
    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    iget-object v0, p1, Lguo;->x:Lgsf;

    .line 106
    .line 107
    invoke-static {v0}, Lgvo;->g(Lgsf;)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_7

    .line 112
    .line 113
    iget-object v0, p1, Lguo;->w:Landroid/widget/ProgressBar;

    .line 114
    .line 115
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 119
    .line 120
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    iget-object v0, p1, Lguo;->w:Landroid/widget/ProgressBar;

    .line 125
    .line 126
    invoke-virtual {v0, v4}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 130
    .line 131
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    :goto_4
    iget-object v0, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 135
    .line 136
    invoke-virtual {v0}, Landroid/widget/ImageView;->getContext()Landroid/content/Context;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v1, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 141
    .line 142
    const v5, 0x7f130259

    .line 143
    .line 144
    .line 145
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {v0, v5, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {v1, p2}, Landroid/widget/ImageView;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    iget-object p2, p1, Lguo;->v:Landroid/widget/ImageView;

    .line 157
    .line 158
    new-instance v0, Lgum;

    .line 159
    .line 160
    invoke-direct {v0, p1, p0}, Lgum;-><init>(Lguo;Lgsf;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 164
    .line 165
    .line 166
    iget p0, p0, Lgsf;->g:I

    .line 167
    .line 168
    and-int/lit8 p2, p0, 0x2

    .line 169
    .line 170
    if-ne p2, v3, :cond_8

    .line 171
    .line 172
    const/16 p2, 0x10

    .line 173
    .line 174
    and-int/2addr p0, p2

    .line 175
    if-ne p0, p2, :cond_8

    .line 176
    .line 177
    iget-object p0, p1, Lguo;->u:Landroid/widget/TextView;

    .line 178
    .line 179
    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :cond_8
    iget-object p0, p1, Lguo;->u:Landroid/widget/TextView;

    .line 184
    .line 185
    invoke-virtual {p0, v4}, Landroid/widget/TextView;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    return-void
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
