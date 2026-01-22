.class public final synthetic Lcbe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcbi;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcbe;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcbe;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcbe;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcbi;Ljava/util/List;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcbe;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcbe;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcbe;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lcbe;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    sget-object v0, Lcbi;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {v0}, Llpf;->m()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "onInputSessionCompletedInternal"

    .line 15
    .line 16
    const/16 v2, 0xbc

    .line 17
    .line 18
    const-string v3, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl"

    .line 19
    .line 20
    const-string v4, "LearningControllerImpl.java"

    .line 21
    .line 22
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    iget-object v1, p0, Lcbe;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lbys;

    .line 31
    .line 32
    iget-object v2, v1, Lbys;->b:Ljava/lang/String;

    .line 33
    .line 34
    const-string v3, "LearningControllerImpl#onInputSessionCompletedInternal: slot: %s, autofillId: %s"

    .line 35
    .line 36
    invoke-virtual {v1}, Lbys;->a()Lboq;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v0, v3, v4, v2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcbe;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcbi;

    .line 46
    .line 47
    iget-object v0, p0, Lcbi;->b:Lcbb;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcbb;->b(Lbys;)Lj$/util/Optional;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lcbd;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcbd;-><init>(Lcbi;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    iget-object v0, p0, Lcbe;->a:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    iget-object p0, p0, Lcbe;->b:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p0, Lcbi;

    .line 73
    .line 74
    iget-object p0, p0, Lcbi;->b:Lcbb;

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lcbb;->d(Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    return-void

    .line 80
    :cond_2
    iget-object v0, p0, Lcbe;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Lcbi;

    .line 83
    .line 84
    iget-object v1, v0, Lcbi;->b:Lcbb;

    .line 85
    .line 86
    iget-object p0, p0, Lcbe;->b:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p0, Lboq;

    .line 89
    .line 90
    invoke-virtual {v1, p0}, Lcbb;->a(Lboq;)Llgq;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    new-instance v1, Lcbd;

    .line 95
    .line 96
    invoke-direct {v1, v0}, Lcbd;-><init>(Lcbi;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p0, v1}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 100
    .line 101
    .line 102
    return-void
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
