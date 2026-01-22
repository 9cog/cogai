.class public final Ldmf;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# instance fields
.field private final c:Landroid/view/WindowManager;

.field private final d:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldmf;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Landroid/view/WindowManager;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldmf;->c:Landroid/view/WindowManager;

    .line 5
    .line 6
    iput-object p2, p0, Ldmf;->d:Landroid/view/View;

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
.method public final a(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Ldmf;->d:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const-string v2, "setWindowFocusable"

    .line 11
    .line 12
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/TypingWindowFlagManager"

    .line 13
    .line 14
    const-string v4, "TypingWindowFlagManager.java"

    .line 15
    .line 16
    if-ne p1, v1, :cond_0

    .line 17
    .line 18
    sget-object p1, Ldmf;->b:Llph;

    .line 19
    .line 20
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Llpe;

    .line 25
    .line 26
    const/16 v1, 0x25

    .line 27
    .line 28
    invoke-interface {p1, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Llpe;

    .line 33
    .line 34
    const-string v1, "setWindowFocusable(): setting window - focusable"

    .line 35
    .line 36
    invoke-interface {p1, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 40
    .line 41
    and-int/lit8 p1, p1, -0x9

    .line 42
    .line 43
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object p1, Ldmf;->b:Llph;

    .line 47
    .line 48
    invoke-virtual {p1}, Llns;->e()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Llpe;

    .line 53
    .line 54
    const/16 v1, 0x28

    .line 55
    .line 56
    invoke-interface {p1, v3, v2, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Llpe;

    .line 61
    .line 62
    const-string v1, "setWindowFocusable(): setting window - NOT foucsable"

    .line 63
    .line 64
    invoke-interface {p1, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 68
    .line 69
    or-int/lit8 p1, p1, 0x8

    .line 70
    .line 71
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 72
    .line 73
    :goto_0
    iget-object p1, p0, Ldmf;->d:Landroid/view/View;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    iget-object p1, p0, Ldmf;->c:Landroid/view/WindowManager;

    .line 82
    .line 83
    iget-object p0, p0, Ldmf;->d:Landroid/view/View;

    .line 84
    .line 85
    invoke-interface {p1, p0, v0}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    return-void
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
