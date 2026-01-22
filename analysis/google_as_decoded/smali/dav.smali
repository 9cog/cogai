.class final Ldav;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loc;


# instance fields
.field final synthetic a:Ldaw;


# direct methods
.method public constructor <init>(Ldaw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldav;->a:Ldaw;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
    .locals 14

    .line 1
    iget-object p0, p0, Ldav;->a:Ldaw;

    .line 2
    .line 3
    iget-boolean v0, p0, Ldaw;->p:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Ldaw;->p:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Ldaw;->bh()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;

    .line 15
    .line 16
    check-cast v0, Lbjx;

    .line 17
    .line 18
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 19
    .line 20
    iget-object v1, v1, Lbkc;->a:Lneh;

    .line 21
    .line 22
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v3, v1

    .line 27
    check-cast v3, Landroid/content/Context;

    .line 28
    .line 29
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 30
    .line 31
    invoke-static {}, Ldxk;->b()Lmar;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    iget-object v1, v1, Lbkc;->aG:Lneh;

    .line 36
    .line 37
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    move-object v5, v1

    .line 42
    check-cast v5, Lclx;

    .line 43
    .line 44
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 45
    .line 46
    invoke-virtual {v1}, Lbkc;->c()Ldgk;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 51
    .line 52
    iget-object v1, v1, Lbkc;->cC:Lneh;

    .line 53
    .line 54
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v7, v1

    .line 59
    check-cast v7, Lbdy;

    .line 60
    .line 61
    iget-object v1, v0, Lbjx;->d:Lbkc;

    .line 62
    .line 63
    iget-object v9, v1, Lbkc;->F:Lneh;

    .line 64
    .line 65
    iget-object v10, v1, Lbkc;->a:Lneh;

    .line 66
    .line 67
    iget-object v11, v1, Lbkc;->cA:Lneh;

    .line 68
    .line 69
    new-instance v1, Lnzn;

    .line 70
    .line 71
    const/4 v12, 0x0

    .line 72
    const/4 v13, 0x0

    .line 73
    move-object v8, v1

    .line 74
    invoke-direct/range {v8 .. v13}, Lnzn;-><init>(Lobt;Lobt;Lobt;[B[B)V

    .line 75
    .line 76
    .line 77
    new-instance v9, Ldbw;

    .line 78
    .line 79
    move-object v2, v9

    .line 80
    invoke-direct/range {v2 .. v8}, Ldbw;-><init>(Landroid/content/Context;Lmar;Lclx;Ldgk;Lbdy;Lnzn;)V

    .line 81
    .line 82
    .line 83
    iput-object v9, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->q:Lacg;

    .line 84
    .line 85
    iget-object v0, v0, Lbjx;->d:Lbkc;

    .line 86
    .line 87
    iget-object v0, v0, Lbkc;->aE:Lneh;

    .line 88
    .line 89
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lcnt;

    .line 94
    .line 95
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSelectionActivity;->r:Lcnt;

    .line 96
    .line 97
    :cond_0
    return-void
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
