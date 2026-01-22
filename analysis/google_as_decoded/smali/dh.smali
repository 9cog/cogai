.class final Ldh;
.super Lxa;
.source "PG"


# instance fields
.field final synthetic a:Ldi;


# direct methods
.method public constructor <init>(Ldi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldh;->a:Ldi;

    .line 2
    .line 3
    invoke-direct {p0}, Lxa;-><init>()V

    .line 4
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
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldh;->a:Ldi;

    .line 2
    .line 3
    iget-object v0, v0, Ldi;->a:Lds;

    .line 4
    .line 5
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/support/v7/widget/ActionBarContextView;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Ldh;->a:Ldi;

    .line 13
    .line 14
    iget-object v0, v0, Ldi;->a:Lds;

    .line 15
    .line 16
    iget-object v1, v0, Lds;->o:Landroid/widget/PopupWindow;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/support/v7/widget/ActionBarContextView;->getParent()Landroid/view/ViewParent;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    instance-of v0, v0, Landroid/view/View;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Ldh;->a:Ldi;

    .line 35
    .line 36
    iget-object v0, v0, Ldi;->a:Lds;

    .line 37
    .line 38
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/support/v7/widget/ActionBarContextView;->getParent()Landroid/view/ViewParent;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/view/View;

    .line 45
    .line 46
    sget v1, Lwt;->a:I

    .line 47
    .line 48
    invoke-static {v0}, Lwl;->i(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    iget-object v0, p0, Ldh;->a:Ldi;

    .line 52
    .line 53
    iget-object v0, v0, Ldi;->a:Lds;

    .line 54
    .line 55
    iget-object v0, v0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/support/v7/widget/ActionBarContextView;->i()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Ldh;->a:Ldi;

    .line 61
    .line 62
    iget-object v0, v0, Ldi;->a:Lds;

    .line 63
    .line 64
    iget-object v0, v0, Lds;->I:Lbdx;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {v0, v1}, Lbdx;->y(Lwz;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Ldh;->a:Ldi;

    .line 71
    .line 72
    iget-object p0, p0, Ldi;->a:Lds;

    .line 73
    .line 74
    iput-object v1, p0, Lds;->I:Lbdx;

    .line 75
    .line 76
    iget-object p0, p0, Lds;->s:Landroid/view/ViewGroup;

    .line 77
    .line 78
    sget v0, Lwt;->a:I

    .line 79
    .line 80
    invoke-static {p0}, Lwl;->i(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    return-void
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
.end method
