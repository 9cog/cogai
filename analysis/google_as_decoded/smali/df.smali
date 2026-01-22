.class final Ldf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lds;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lds;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldf;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ldf;->a:Lds;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Ldf;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Ldf;->a:Lds;

    .line 7
    .line 8
    iget v2, v0, Lds;->F:I

    .line 9
    .line 10
    and-int/lit8 v2, v2, 0x1

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lds;->y(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Ldf;->a:Lds;

    .line 18
    .line 19
    iget v2, v0, Lds;->F:I

    .line 20
    .line 21
    and-int/lit16 v2, v2, 0x1000

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const/16 v2, 0x6c

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Lds;->y(I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object p0, p0, Ldf;->a:Lds;

    .line 31
    .line 32
    iput-boolean v1, p0, Lds;->E:Z

    .line 33
    .line 34
    iput v1, p0, Lds;->F:I

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    iget-object v0, p0, Ldf;->a:Lds;

    .line 38
    .line 39
    iget-object v2, v0, Lds;->o:Landroid/widget/PopupWindow;

    .line 40
    .line 41
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 42
    .line 43
    const/16 v3, 0x37

    .line 44
    .line 45
    invoke-virtual {v2, v0, v3, v1, v1}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Ldf;->a:Lds;

    .line 49
    .line 50
    invoke-virtual {v0}, Lds;->z()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Ldf;->a:Lds;

    .line 54
    .line 55
    invoke-virtual {v0}, Lds;->I()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/high16 v2, 0x3f800000    # 1.0f

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, Ldf;->a:Lds;

    .line 64
    .line 65
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/ActionBarContextView;->setAlpha(F)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Ldf;->a:Lds;

    .line 72
    .line 73
    iget-object v1, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 74
    .line 75
    invoke-static {v1}, Lwt;->j(Landroid/view/View;)Lbdx;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1, v2}, Lbdx;->w(F)V

    .line 80
    .line 81
    .line 82
    iput-object v1, v0, Lds;->I:Lbdx;

    .line 83
    .line 84
    iget-object v0, p0, Ldf;->a:Lds;

    .line 85
    .line 86
    iget-object v0, v0, Lds;->I:Lbdx;

    .line 87
    .line 88
    new-instance v1, Lde;

    .line 89
    .line 90
    invoke-direct {v1, p0}, Lde;-><init>(Ldf;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Lbdx;->y(Lwz;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_3
    iget-object v0, p0, Ldf;->a:Lds;

    .line 98
    .line 99
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Landroid/support/v7/widget/ActionBarContextView;->setAlpha(F)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Ldf;->a:Lds;

    .line 105
    .line 106
    iget-object p0, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 107
    .line 108
    invoke-virtual {p0, v1}, Landroid/support/v7/widget/ActionBarContextView;->setVisibility(I)V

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
