.class public final synthetic Lgfk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgfk;->a:Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;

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
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, Lgfk;->a:Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;->p:Legr;

    .line 4
    .line 5
    sget-object v1, Lbgp;->a:Lbgp;

    .line 6
    .line 7
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lmrz;->aW:Lmrz;

    .line 12
    .line 13
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 14
    .line 15
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lmns;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 25
    .line 26
    check-cast v3, Lbgp;

    .line 27
    .line 28
    iget v2, v2, Lmrz;->bu:I

    .line 29
    .line 30
    iput v2, v3, Lbgp;->c:I

    .line 31
    .line 32
    iget v2, v3, Lbgp;->b:I

    .line 33
    .line 34
    or-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    iput v2, v3, Lbgp;->b:I

    .line 37
    .line 38
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lbgp;

    .line 43
    .line 44
    invoke-interface {v0, v1}, Legr;->s(Lbgp;)V

    .line 45
    .line 46
    .line 47
    sget-object v0, Lfly;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "onCreate"

    .line 54
    .line 55
    const/16 v2, 0x2d

    .line 56
    .line 57
    const-string v3, "com/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity"

    .line 58
    .line 59
    const-string v4, "AsiSettingsActivity.java"

    .line 60
    .line 61
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Llpe;

    .line 66
    .line 67
    const-string v1, "ASI settings opened"

    .line 68
    .line 69
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const v0, 0x7f13002d

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;->setTitle(I)V

    .line 76
    .line 77
    .line 78
    const v0, 0x7f0d00b5

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;->setContentView(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/settings/ui/user/AsiSettingsActivity;->bj()Lbd;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    new-instance v0, Ld;

    .line 89
    .line 90
    invoke-direct {v0, p0}, Ld;-><init>(Lbd;)V

    .line 91
    .line 92
    .line 93
    new-instance p0, Lgfl;

    .line 94
    .line 95
    invoke-direct {p0}, Lgfl;-><init>()V

    .line 96
    .line 97
    .line 98
    const v1, 0x7f0a016a

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1, p0}, Lbp;->n(ILac;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Lbp;->i()V

    .line 105
    .line 106
    .line 107
    return-void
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
