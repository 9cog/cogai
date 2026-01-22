.class final Ldk;
.super Ler;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field final synthetic c:Lds;

.field private e:Z


# direct methods
.method public constructor <init>(Lds;Landroid/view/Window$Callback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldk;->c:Lds;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ler;-><init>(Landroid/view/Window$Callback;)V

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
.method public final a(Landroid/view/Window$Callback;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Ldk;->e:Z

    .line 4
    .line 5
    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iput-boolean v1, p0, Ldk;->e:Z

    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    iput-boolean v1, p0, Ldk;->e:Z

    .line 13
    .line 14
    throw p1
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

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldk;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ler;->d:Landroid/view/Window$Callback;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v0, p0, Ldk;->c:Lds;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lds;->E(Landroid/view/KeyEvent;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-super {p0, p1}, Ler;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 30
    return p0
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

.method public final dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    invoke-super {p0, p1}, Ler;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_6

    .line 7
    .line 8
    iget-object p0, p0, Ldk;->c:Lds;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Lds;->b()Lck;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    check-cast v2, Lec;

    .line 22
    .line 23
    iget-object v2, v2, Lec;->f:Leb;

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_0
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getDeviceId()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v4, -0x1

    .line 36
    :goto_0
    invoke-static {v4}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eq v4, v1, :cond_2

    .line 45
    .line 46
    move v4, v1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v4, v3

    .line 49
    :goto_1
    iget-object v2, v2, Leb;->a:Lfg;

    .line 50
    .line 51
    invoke-interface {v2, v4}, Landroid/view/Menu;->setQwertyMode(Z)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2, v0, p1, v3}, Landroid/view/Menu;->performShortcut(ILandroid/view/KeyEvent;I)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    :goto_2
    iget-object v0, p0, Lds;->z:Ldq;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {p0, v0, v2, p1}, Lds;->M(Ldq;ILandroid/view/KeyEvent;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    iget-object p0, p0, Lds;->z:Ldq;

    .line 76
    .line 77
    if-eqz p0, :cond_6

    .line 78
    .line 79
    iput-boolean v1, p0, Ldq;->l:Z

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    iget-object v0, p0, Lds;->z:Ldq;

    .line 83
    .line 84
    if-nez v0, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0, v3}, Lds;->L(I)Ldq;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v0, p1}, Lds;->H(Ldq;Landroid/view/KeyEvent;)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-virtual {p0, v0, v2, p1}, Lds;->M(Ldq;ILandroid/view/KeyEvent;)Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    iput-boolean v3, v0, Ldq;->k:Z

    .line 102
    .line 103
    if-nez p0, :cond_6

    .line 104
    .line 105
    :cond_5
    return v3

    .line 106
    :cond_6
    :goto_3
    return v1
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

.method public final onContentChanged()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldk;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ler;->d:Landroid/view/Window$Callback;

    .line 6
    .line 7
    invoke-interface {p0}, Landroid/view/Window$Callback;->onContentChanged()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    instance-of p1, p2, Lfg;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    move p1, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return v0

    .line 11
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Ler;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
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

.method public final onMenuOpened(ILandroid/view/Menu;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Ler;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x6c

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ne p1, p2, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Ldk;->c:Lds;

    .line 10
    .line 11
    invoke-virtual {p0}, Lds;->b()Lck;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lck;->b(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return v0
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

.method public final onPanelClosed(ILandroid/view/Menu;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ldk;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ler;->d:Landroid/view/Window$Callback;

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-super {p0, p1, p2}, Ler;->onPanelClosed(ILandroid/view/Menu;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Ldk;->c:Lds;

    .line 15
    .line 16
    const/16 p2, 0x6c

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    if-ne p1, p2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lds;->b()Lck;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lck;->b(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    if-nez p1, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lds;->L(I)Ldq;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-boolean p2, p1, Ldq;->m:Z

    .line 38
    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0}, Lds;->x(Ldq;Z)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 3

    .line 1
    instance-of v0, p3, Lfg;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lfg;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    const/4 v1, 0x0

    .line 11
    if-nez p1, :cond_2

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move p1, v1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    return v1

    .line 18
    :cond_2
    :goto_1
    if-eqz v0, :cond_3

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    iput-boolean v2, v0, Lfg;->j:Z

    .line 22
    .line 23
    :cond_3
    invoke-super {p0, p1, p2, p3}, Ler;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    iput-boolean v1, v0, Lfg;->j:Z

    .line 30
    .line 31
    :cond_4
    return p0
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

.method public final onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ldk;->c:Lds;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lds;->L(I)Ldq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Ldq;->h:Lfg;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-super {p0, p1, v0, p3}, Ler;->onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-super {p0, p1, p2, p3}, Ler;->onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V

    .line 17
    .line 18
    .line 19
    return-void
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

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 0

    .line 1
    const/4 p0, 0x0

    return-object p0
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 7

    .line 2
    iget-object v0, p0, Ldk;->c:Lds;

    iget-boolean v1, v0, Lds;->q:Z

    if-eqz v1, :cond_f

    if-eqz p2, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object p2, v0, Lds;->h:Landroid/content/Context;

    new-instance v0, Lek;

    invoke-direct {v0, p2, p1}, Lek;-><init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V

    iget-object p0, p0, Ldk;->c:Lds;

    iget-object p1, p0, Lds;->m:Lei;

    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p1}, Lei;->f()V

    :cond_1
    new-instance p1, Ldi;

    invoke-direct {p1, p0, v0}, Ldi;-><init>(Lds;Leh;)V

    .line 4
    invoke-virtual {p0}, Lds;->b()Lck;

    move-result-object p2

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz p2, :cond_4

    check-cast p2, Lec;

    iget-object v4, p2, Lec;->f:Leb;

    if-eqz v4, :cond_2

    .line 5
    invoke-virtual {v4}, Leb;->f()V

    :cond_2
    iget-object v4, p2, Lec;->b:Landroid/support/v7/widget/ActionBarOverlayLayout;

    .line 6
    invoke-virtual {v4, v3}, Landroid/support/v7/widget/ActionBarOverlayLayout;->k(Z)V

    iget-object v4, p2, Lec;->d:Landroid/support/v7/widget/ActionBarContextView;

    .line 7
    invoke-virtual {v4}, Landroid/support/v7/widget/ActionBarContextView;->i()V

    new-instance v4, Leb;

    iget-object v5, p2, Lec;->d:Landroid/support/v7/widget/ActionBarContextView;

    .line 8
    invoke-virtual {v5}, Landroid/support/v7/widget/ActionBarContextView;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v4, p2, v5, p1}, Leb;-><init>(Lec;Landroid/content/Context;Leh;)V

    iget-object v5, v4, Leb;->a:Lfg;

    .line 9
    invoke-virtual {v5}, Lfg;->s()V

    :try_start_0
    iget-object v5, v4, Leb;->b:Leh;

    iget-object v6, v4, Leb;->a:Lfg;

    .line 10
    invoke-interface {v5, v4, v6}, Leh;->c(Lei;Landroid/view/Menu;)Z

    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v6, v4, Leb;->a:Lfg;

    .line 11
    invoke-virtual {v6}, Lfg;->r()V

    if-eqz v5, :cond_3

    iput-object v4, p2, Lec;->f:Leb;

    .line 12
    invoke-virtual {v4}, Leb;->g()V

    iget-object v5, p2, Lec;->d:Landroid/support/v7/widget/ActionBarContextView;

    .line 13
    invoke-virtual {v5, v4}, Landroid/support/v7/widget/ActionBarContextView;->h(Lei;)V

    .line 14
    invoke-virtual {p2, v1}, Lec;->g(Z)V

    goto :goto_0

    :cond_3
    move-object v4, v2

    :goto_0
    iput-object v4, p0, Lds;->m:Lei;

    goto :goto_1

    :catchall_0
    move-exception p0

    .line 15
    iget-object p1, v4, Leb;->a:Lfg;

    .line 16
    invoke-virtual {p1}, Lfg;->r()V

    .line 17
    throw p0

    .line 18
    :cond_4
    :goto_1
    iget-object p2, p0, Lds;->m:Lei;

    if-nez p2, :cond_d

    .line 19
    invoke-virtual {p0}, Lds;->z()V

    iget-object p2, p0, Lds;->m:Lei;

    if-eqz p2, :cond_5

    .line 20
    invoke-virtual {p2}, Lei;->f()V

    :cond_5
    iget-object p2, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    if-nez p2, :cond_8

    iget-boolean p2, p0, Lds;->x:Z

    if-eqz p2, :cond_7

    new-instance p2, Landroid/util/TypedValue;

    .line 21
    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    iget-object v4, p0, Lds;->h:Landroid/content/Context;

    .line 22
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    const v5, 0x7f04000e

    .line 23
    invoke-virtual {v4, v5, p2, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 24
    iget v5, p2, Landroid/util/TypedValue;->resourceId:I

    if-eqz v5, :cond_6

    iget-object v5, p0, Lds;->h:Landroid/content/Context;

    .line 25
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    .line 26
    invoke-virtual {v5, v4}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 27
    iget v4, p2, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v5, v4, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    iget-object v4, p0, Lds;->h:Landroid/content/Context;

    new-instance v6, Los;

    .line 28
    invoke-direct {v6, v4, v3}, Los;-><init>(Landroid/content/Context;I)V

    .line 29
    invoke-virtual {v6}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    invoke-virtual {v4, v5}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    goto :goto_2

    .line 30
    :cond_6
    iget-object v6, p0, Lds;->h:Landroid/content/Context;

    .line 31
    :goto_2
    new-instance v4, Landroid/support/v7/widget/ActionBarContextView;

    .line 32
    invoke-direct {v4, v6}, Landroid/support/v7/widget/ActionBarContextView;-><init>(Landroid/content/Context;)V

    iput-object v4, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    new-instance v4, Landroid/widget/PopupWindow;

    const v5, 0x7f04001d

    .line 33
    invoke-direct {v4, v6, v2, v5}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v4, p0, Lds;->o:Landroid/widget/PopupWindow;

    iget-object v4, p0, Lds;->o:Landroid/widget/PopupWindow;

    const/4 v5, 0x2

    .line 34
    invoke-virtual {v4, v5}, Landroid/widget/PopupWindow;->setWindowLayoutType(I)V

    iget-object v4, p0, Lds;->o:Landroid/widget/PopupWindow;

    iget-object v5, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 35
    invoke-virtual {v4, v5}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    iget-object v4, p0, Lds;->o:Landroid/widget/PopupWindow;

    const/4 v5, -0x1

    .line 36
    invoke-virtual {v4, v5}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 37
    invoke-virtual {v6}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    const v5, 0x7f040008

    invoke-virtual {v4, v5, p2, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 38
    iget p2, p2, Landroid/util/TypedValue;->data:I

    .line 39
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 40
    invoke-static {p2, v1}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p2

    iget-object v1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    iput p2, v1, Landroid/support/v7/widget/ActionBarContextView;->e:I

    iget-object p2, p0, Lds;->o:Landroid/widget/PopupWindow;

    const/4 v1, -0x2

    .line 41
    invoke-virtual {p2, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    new-instance p2, Ldf;

    invoke-direct {p2, p0, v3}, Ldf;-><init>(Lds;I)V

    iput-object p2, p0, Lds;->p:Ljava/lang/Runnable;

    goto :goto_3

    .line 42
    :cond_7
    iget-object p2, p0, Lds;->s:Landroid/view/ViewGroup;

    const v1, 0x7f0a0046

    .line 43
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/support/v7/widget/ViewStubCompat;

    if-eqz p2, :cond_8

    .line 44
    invoke-virtual {p0}, Lds;->s()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    iput-object v1, p2, Landroid/support/v7/widget/ViewStubCompat;->a:Landroid/view/LayoutInflater;

    .line 45
    invoke-virtual {p2}, Landroid/support/v7/widget/ViewStubCompat;->a()Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/support/v7/widget/ActionBarContextView;

    iput-object p2, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 46
    :cond_8
    :goto_3
    iget-object p2, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    if-eqz p2, :cond_c

    .line 47
    invoke-virtual {p0}, Lds;->z()V

    iget-object p2, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 48
    invoke-virtual {p2}, Landroid/support/v7/widget/ActionBarContextView;->i()V

    new-instance p2, Lej;

    iget-object v1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 49
    invoke-virtual {v1}, Landroid/support/v7/widget/ActionBarContextView;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v4, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    invoke-direct {p2, v1, v4, p1}, Lej;-><init>(Landroid/content/Context;Landroid/support/v7/widget/ActionBarContextView;Leh;)V

    iget-object v1, p2, Lej;->a:Lfg;

    .line 50
    invoke-interface {p1, p2, v1}, Leh;->c(Lei;Landroid/view/Menu;)Z

    move-result p1

    if-eqz p1, :cond_b

    .line 51
    invoke-virtual {p2}, Lei;->g()V

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 52
    invoke-virtual {p1, p2}, Landroid/support/v7/widget/ActionBarContextView;->h(Lei;)V

    iput-object p2, p0, Lds;->m:Lei;

    .line 53
    invoke-virtual {p0}, Lds;->I()Z

    move-result p1

    const/high16 p2, 0x3f800000    # 1.0f

    if-eqz p1, :cond_9

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    const/4 v1, 0x0

    .line 54
    invoke-virtual {p1, v1}, Landroid/support/v7/widget/ActionBarContextView;->setAlpha(F)V

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 55
    invoke-static {p1}, Lwt;->j(Landroid/view/View;)Lbdx;

    move-result-object p1

    invoke-virtual {p1, p2}, Lbdx;->w(F)V

    iput-object p1, p0, Lds;->I:Lbdx;

    iget-object p1, p0, Lds;->I:Lbdx;

    new-instance p2, Ldg;

    invoke-direct {p2, p0}, Ldg;-><init>(Lds;)V

    .line 56
    invoke-virtual {p1, p2}, Lbdx;->y(Lwz;)V

    goto :goto_4

    .line 57
    :cond_9
    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 58
    invoke-virtual {p1, p2}, Landroid/support/v7/widget/ActionBarContextView;->setAlpha(F)V

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 59
    invoke-virtual {p1, v3}, Landroid/support/v7/widget/ActionBarContextView;->setVisibility(I)V

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 60
    invoke-virtual {p1}, Landroid/support/v7/widget/ActionBarContextView;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_a

    iget-object p1, p0, Lds;->n:Landroid/support/v7/widget/ActionBarContextView;

    .line 61
    invoke-virtual {p1}, Landroid/support/v7/widget/ActionBarContextView;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget p2, Lwt;->a:I

    .line 62
    invoke-static {p1}, Lwl;->i(Landroid/view/View;)V

    .line 63
    :cond_a
    :goto_4
    iget-object p1, p0, Lds;->o:Landroid/widget/PopupWindow;

    if-eqz p1, :cond_c

    iget-object p1, p0, Lds;->i:Landroid/view/Window;

    .line 64
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object p2, p0, Lds;->p:Ljava/lang/Runnable;

    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_5

    .line 65
    :cond_b
    iput-object v2, p0, Lds;->m:Lei;

    .line 66
    :cond_c
    :goto_5
    invoke-virtual {p0}, Lds;->D()V

    .line 67
    :cond_d
    invoke-virtual {p0}, Lds;->D()V

    iget-object p0, p0, Lds;->m:Lei;

    if-eqz p0, :cond_e

    .line 68
    invoke-virtual {v0, p0}, Lek;->e(Lei;)Landroid/view/ActionMode;

    move-result-object p0

    return-object p0

    :cond_e
    return-object v2

    .line 69
    :cond_f
    :goto_6
    invoke-super {p0, p1, p2}, Ler;->onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p0

    return-object p0
.end method
