.class public final synthetic Ldkm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldkm;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldkm;->a:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, Ldkm;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    iget-object p0, p0, Ldkm;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Ldko;

    .line 11
    .line 12
    iget-object v0, p0, Ldko;->g:Ldkp;

    .line 13
    .line 14
    iget-object v0, v0, Ldkp;->j:Ldig;

    .line 15
    .line 16
    iget-object v0, v0, Ldig;->d:Ldit;

    .line 17
    .line 18
    iget-object v1, v0, Ldit;->g:Ldki;

    .line 19
    .line 20
    invoke-interface {v1}, Ldki;->y()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v0, Ldit;->y:Ldiv;

    .line 27
    .line 28
    invoke-virtual {v1}, Ldiv;->c()V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, Ldit;->g:Ldki;

    .line 32
    .line 33
    invoke-interface {v1}, Ldki;->n()V

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, Ldit;->y:Ldiv;

    .line 37
    .line 38
    invoke-virtual {v0}, Ldiv;->d()V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p0, p0, Ldko;->g:Ldkp;

    .line 42
    .line 43
    invoke-virtual {p0}, Ldkp;->a()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object p0, p0, Ldkm;->a:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, Ldkk;

    .line 50
    .line 51
    invoke-virtual {p0}, Ldkk;->a()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 56
    .line 57
    const-string v1, "com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Ldkm;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Ldig;

    .line 65
    .line 66
    iget-object p0, p0, Ldig;->d:Ldit;

    .line 67
    .line 68
    iget-object p0, p0, Ldit;->H:Landroid/content/Context;

    .line 69
    .line 70
    invoke-static {p0}, Ladg;->a(Landroid/content/Context;)Ladg;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0, v0}, Ladg;->d(Landroid/content/Intent;)V

    .line 75
    .line 76
    .line 77
    return-void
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
