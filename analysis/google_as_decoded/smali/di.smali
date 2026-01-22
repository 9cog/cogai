.class final Ldi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Leh;


# instance fields
.field final synthetic a:Lds;

.field private final b:Leh;


# direct methods
.method public constructor <init>(Lds;Leh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldi;->a:Lds;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Ldi;->b:Leh;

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
.method public final a(Lei;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldi;->b:Leh;

    .line 2
    .line 3
    check-cast v0, Lek;

    .line 4
    .line 5
    iget-object v1, v0, Lek;->a:Landroid/view/ActionMode$Callback;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lek;->e(Lei;)Landroid/view/ActionMode;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v1, p1}, Landroid/view/ActionMode$Callback;->onDestroyActionMode(Landroid/view/ActionMode;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Ldi;->a:Lds;

    .line 15
    .line 16
    iget-object v0, p1, Lds;->o:Landroid/widget/PopupWindow;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lds;->i:Landroid/view/Window;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Ldi;->a:Lds;

    .line 27
    .line 28
    iget-object v0, v0, Lds;->p:Ljava/lang/Runnable;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, Ldi;->a:Lds;

    .line 34
    .line 35
    iget-object v0, p1, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lds;->z()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Ldi;->a:Lds;

    .line 43
    .line 44
    iget-object v0, p1, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 45
    .line 46
    invoke-static {v0}, Lwt;->j(Landroid/view/View;)Lbdx;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1}, Lbdx;->w(F)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p1, Lds;->I:Lbdx;

    .line 55
    .line 56
    iget-object p1, p0, Ldi;->a:Lds;

    .line 57
    .line 58
    iget-object p1, p1, Lds;->I:Lbdx;

    .line 59
    .line 60
    new-instance v0, Ldh;

    .line 61
    .line 62
    invoke-direct {v0, p0}, Ldh;-><init>(Ldi;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lbdx;->y(Lwz;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    iget-object p1, p0, Ldi;->a:Lds;

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    iput-object v0, p1, Lds;->m:Lei;

    .line 72
    .line 73
    iget-object p1, p1, Lds;->s:Landroid/view/ViewGroup;

    .line 74
    .line 75
    sget v0, Lwt;->a:I

    .line 76
    .line 77
    invoke-static {p1}, Lwl;->i(Landroid/view/View;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, p0, Ldi;->a:Lds;

    .line 81
    .line 82
    invoke-virtual {p0}, Lds;->D()V

    .line 83
    .line 84
    .line 85
    return-void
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

.method public final b(Lei;Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    iget-object p0, p0, Ldi;->b:Leh;

    .line 2
    .line 3
    check-cast p0, Lek;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lek;->e(Lei;)Landroid/view/ActionMode;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Lfn;

    .line 10
    .line 11
    iget-object v1, p0, Lek;->b:Landroid/content/Context;

    .line 12
    .line 13
    invoke-direct {v0, v1, p2}, Lfn;-><init>(Landroid/content/Context;Lur;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lek;->a:Landroid/view/ActionMode$Callback;

    .line 17
    .line 18
    invoke-interface {p0, p1, v0}, Landroid/view/ActionMode$Callback;->onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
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

.method public final c(Lei;Landroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Ldi;->b:Leh;

    .line 2
    .line 3
    check-cast p0, Lek;

    .line 4
    .line 5
    iget-object v0, p0, Lek;->a:Landroid/view/ActionMode$Callback;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lek;->e(Lei;)Landroid/view/ActionMode;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p2}, Lek;->f(Landroid/view/Menu;)Landroid/view/Menu;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {v0, p1, p0}, Landroid/view/ActionMode$Callback;->onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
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

.method public final d(Lei;Landroid/view/Menu;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldi;->a:Lds;

    .line 2
    .line 3
    iget-object v0, v0, Lds;->s:Landroid/view/ViewGroup;

    .line 4
    .line 5
    sget v1, Lwt;->a:I

    .line 6
    .line 7
    invoke-static {v0}, Lwl;->i(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Ldi;->b:Leh;

    .line 11
    .line 12
    check-cast p0, Lek;

    .line 13
    .line 14
    iget-object v0, p0, Lek;->a:Landroid/view/ActionMode$Callback;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lek;->e(Lei;)Landroid/view/ActionMode;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p2}, Lek;->f(Landroid/view/Menu;)Landroid/view/Menu;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {v0, p1, p0}, Landroid/view/ActionMode$Callback;->onPrepareActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    .line 25
    .line 26
    .line 27
    return-void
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
