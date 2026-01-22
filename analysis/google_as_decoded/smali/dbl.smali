.class public final synthetic Ldbl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ldbp;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ldbp;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldbl;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldbl;->a:Ldbp;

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
.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget v0, p0, Ldbl;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object p0, p0, Ldbl;->a:Ldbp;

    .line 6
    .line 7
    iget-boolean v0, p0, Ldbp;->x:Z

    .line 8
    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    iput-boolean v0, p0, Ldbp;->x:Z

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x7f08010a

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Ldbp;->t:Landroid/widget/ImageButton;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Landroid/widget/ImageButton;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Ldbp;->t:Landroid/widget/ImageButton;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    const v0, 0x7f1300fb

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object v0, p0, Ldbp;->t:Landroid/widget/ImageButton;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Landroid/widget/ImageButton;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Ldbp;->w:Ldbn;

    .line 48
    .line 49
    iget-boolean v0, p0, Ldbp;->x:Z

    .line 50
    .line 51
    const-string v1, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel"

    .line 52
    .line 53
    const-string v2, "TtsVoicesViewModel.java"

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    check-cast p1, Ldax;

    .line 58
    .line 59
    invoke-virtual {p1, p0}, Ldax;->f(Ldbp;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_0

    .line 64
    .line 65
    iget-object v3, p1, Ldax;->g:Ldbv;

    .line 66
    .line 67
    iget-object p1, p1, Ldax;->h:Ljava/util/Locale;

    .line 68
    .line 69
    invoke-static {p0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    new-instance v4, Lpac;

    .line 73
    .line 74
    invoke-direct {v4, p0}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object p0, Ldbv;->a:Llph;

    .line 78
    .line 79
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Llpe;

    .line 84
    .line 85
    const-string v5, "playVoiceSample"

    .line 86
    .line 87
    const/16 v6, 0x78

    .line 88
    .line 89
    invoke-interface {p0, v1, v5, v6, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    check-cast p0, Llpe;

    .line 94
    .line 95
    const-string v1, "TypingVoicesViewModel::playVoiceSample(): Language: %s. Voice: %s"

    .line 96
    .line 97
    invoke-interface {p0, v1, p1, v0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    new-instance p0, Ldbr;

    .line 101
    .line 102
    invoke-direct {p0, v3, p1, v0, v4}, Ldbr;-><init>(Ldbv;Ljava/util/Locale;Ljava/lang/String;Lpac;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, v3, Ldbv;->g:Lmar;

    .line 106
    .line 107
    invoke-interface {p1, p0}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 108
    .line 109
    .line 110
    :cond_0
    return-void

    .line 111
    :cond_1
    check-cast p1, Ldax;

    .line 112
    .line 113
    iget-object p0, p1, Ldax;->g:Ldbv;

    .line 114
    .line 115
    sget-object p1, Ldbv;->a:Llph;

    .line 116
    .line 117
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Llpe;

    .line 122
    .line 123
    const-string v0, "stopVoiceSample"

    .line 124
    .line 125
    const/16 v3, 0x89

    .line 126
    .line 127
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Llpe;

    .line 132
    .line 133
    const-string v0, "TypingVoicesViewModel::stopVoiceSample(): Stopping voice sample player..."

    .line 134
    .line 135
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    new-instance p1, Ldbq;

    .line 139
    .line 140
    invoke-direct {p1, p0}, Ldbq;-><init>(Ldbv;)V

    .line 141
    .line 142
    .line 143
    iget-object p0, p0, Ldbv;->g:Lmar;

    .line 144
    .line 145
    invoke-interface {p0, p1}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_2
    iget-object p0, p0, Ldbl;->a:Ldbp;

    .line 150
    .line 151
    iget-object p0, p0, Ldbp;->t:Landroid/widget/ImageButton;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/widget/ImageButton;->performClick()Z

    .line 154
    .line 155
    .line 156
    return-void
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
