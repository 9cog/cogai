.class final Lnps;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lnps;->c:I

    iput-object p2, p0, Lnps;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnps;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I[B)V
    .locals 0

    .line 2
    iput p3, p0, Lnps;->c:I

    iput-object p2, p0, Lnps;->b:Ljava/lang/Object;

    iput-object p1, p0, Lnps;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lnps;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lnps;->b:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object p0, p0, Lnps;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lnpy;

    .line 19
    .line 20
    iget-object p0, p0, Lnpy;->c:Logl;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Logl;->af(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v0, p0, Lnps;->a:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object p0, p0, Lnps;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lnpy;

    .line 31
    .line 32
    iget-object p0, p0, Lnpy;->c:Logl;

    .line 33
    .line 34
    check-cast v0, Lniy;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Logl;->ae(Lniy;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, p0, Lnps;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object p0, p0, Lnps;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lnpz;

    .line 45
    .line 46
    iget-object p0, p0, Lnpz;->b:Lnfz;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lnfz;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    iget-object v0, p0, Lnps;->b:Ljava/lang/Object;

    .line 53
    .line 54
    sget-object v2, Lnkf;->e:Lnkf;

    .line 55
    .line 56
    check-cast v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v2, v0}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object p0, p0, Lnps;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Lnpz;

    .line 69
    .line 70
    invoke-virtual {p0, v0, v1}, Lnpz;->g(Lnkf;Z)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    iget-object v0, p0, Lnps;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lnkf;

    .line 77
    .line 78
    iget-object v1, v0, Lnkf;->p:Ljava/lang/Throwable;

    .line 79
    .line 80
    iget-object v0, v0, Lnkf;->o:Ljava/lang/String;

    .line 81
    .line 82
    iget-object p0, p0, Lnps;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p0, Lnpz;

    .line 85
    .line 86
    iget-object p0, p0, Lnpz;->b:Lnfz;

    .line 87
    .line 88
    invoke-virtual {p0, v0, v1}, Lnfz;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    return-void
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
