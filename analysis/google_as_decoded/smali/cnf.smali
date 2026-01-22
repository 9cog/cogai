.class public final synthetic Lcnf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcnl;


# instance fields
.field public final synthetic a:Lcnq;

.field public final synthetic b:Lclw;


# direct methods
.method public synthetic constructor <init>(Lcnq;Lclw;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcnf;->a:Lcnq;

    .line 5
    .line 6
    iput-object p2, p0, Lcnf;->b:Lclw;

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
.method public final a(Lcky;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcnf;->a:Lcnq;

    .line 2
    .line 3
    iget-object v1, v0, Lcnq;->g:Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, Lcnf;->b:Lclw;

    .line 6
    .line 7
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lcnq;->h:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Llgy;

    .line 17
    .line 18
    invoke-interface {p0, v1}, Lclw;->aY(Llgy;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lcnq;->c:Lcji;

    .line 22
    .line 23
    invoke-interface {v1}, Lcji;->S()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    iget-object v1, v0, Lcnq;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    iget-object p1, p1, Lcky;->b:Lckn;

    .line 32
    .line 33
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 34
    .line 35
    invoke-interface {p1}, Lckn;->f()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v1, v2, p1}, La;->s(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    iget-object p1, v0, Lcnq;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/util/Locale;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object p1, p1, Lcky;->b:Lckn;

    .line 56
    .line 57
    invoke-interface {p1}, Lckn;->e()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :goto_0
    invoke-interface {p0, p1}, Lclw;->j(Ljava/util/Locale;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, v0, Lcnq;->c:Lcji;

    .line 69
    .line 70
    invoke-interface {p1}, Lcji;->am()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Lcnq;->q()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_3

    .line 78
    .line 79
    iget-object p1, v0, Lcnq;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Lj$/util/Optional;

    .line 86
    .line 87
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_1

    .line 92
    .line 93
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    sget-object v1, Ldzi;->a:Ldzi;

    .line 98
    .line 99
    invoke-interface {p0, p1, v1}, Lclw;->k(Lj$/util/Optional;Ldzi;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_1
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Ljava/util/Locale;

    .line 108
    .line 109
    new-instance v2, Lcnc;

    .line 110
    .line 111
    invoke-direct {v2, p1}, Lcnc;-><init>(Lj$/util/Optional;)V

    .line 112
    .line 113
    .line 114
    iget-object v3, v0, Lcnq;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Llgy;

    .line 121
    .line 122
    invoke-virtual {v3, v1}, Llgy;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    check-cast v1, Ljava/lang/Integer;

    .line 127
    .line 128
    if-nez v1, :cond_2

    .line 129
    .line 130
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 135
    .line 136
    .line 137
    :goto_1
    iget-object v1, v0, Lcnq;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Ldzi;

    .line 144
    .line 145
    invoke-interface {p0, p1, v1}, Lclw;->k(Lj$/util/Optional;Ldzi;)V

    .line 146
    .line 147
    .line 148
    :cond_3
    :goto_2
    iget-object p1, v0, Lcnq;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    invoke-interface {p0, p1}, Lclw;->c(Z)V

    .line 155
    .line 156
    .line 157
    return-void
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
