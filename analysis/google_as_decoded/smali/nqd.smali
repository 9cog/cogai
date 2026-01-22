.class final Lnqd;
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
    iput p3, p0, Lnqd;->c:I

    iput-object p2, p0, Lnqd;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnqd;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I[B)V
    .locals 0

    .line 2
    iput p3, p0, Lnqd;->c:I

    iput-object p2, p0, Lnqd;->b:Ljava/lang/Object;

    iput-object p1, p0, Lnqd;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lnqd;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object p0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lnqh;

    .line 25
    .line 26
    iget-object p0, p0, Lnqh;->a:Lnpd;

    .line 27
    .line 28
    check-cast v0, Lniy;

    .line 29
    .line 30
    invoke-interface {p0, v0}, Lnpd;->c(Lniy;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object v0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 35
    .line 36
    iget-object p0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lnqh;

    .line 39
    .line 40
    iget-object p0, p0, Lnqh;->a:Lnpd;

    .line 41
    .line 42
    invoke-interface {p0, v0}, Lnpd;->d(Lnxt;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object p0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Lnqi;

    .line 51
    .line 52
    iget-object p0, p0, Lnqi;->e:Lnpb;

    .line 53
    .line 54
    check-cast v0, Lnkf;

    .line 55
    .line 56
    invoke-interface {p0, v0}, Lnpb;->c(Lnkf;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    iget-object v0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 61
    .line 62
    iget-object p0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lnqi;

    .line 65
    .line 66
    iget-object p0, p0, Lnqi;->e:Lnpb;

    .line 67
    .line 68
    check-cast v0, Ljava/io/InputStream;

    .line 69
    .line 70
    invoke-interface {p0, v0}, Lnpb;->n(Ljava/io/InputStream;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    iget-object v0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 75
    .line 76
    iget-object p0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p0, Lnqi;

    .line 79
    .line 80
    iget-object p0, p0, Lnqi;->e:Lnpb;

    .line 81
    .line 82
    check-cast v0, Lngu;

    .line 83
    .line 84
    invoke-interface {p0, v0}, Lnpb;->i(Lngu;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    iget-object v0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 89
    .line 90
    iget-object p0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, Lnqi;

    .line 93
    .line 94
    iget-object p0, p0, Lnqi;->e:Lnpb;

    .line 95
    .line 96
    invoke-interface {p0, v0}, Lnpb;->h(Lngf;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_5
    iget-object v0, p0, Lnqd;->a:Ljava/lang/Object;

    .line 101
    .line 102
    iget-object p0, p0, Lnqd;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast p0, Lnqi;

    .line 105
    .line 106
    iget-object p0, p0, Lnqi;->e:Lnpb;

    .line 107
    .line 108
    check-cast v0, Lngx;

    .line 109
    .line 110
    invoke-interface {p0, v0}, Lnpb;->j(Lngx;)V

    .line 111
    .line 112
    .line 113
    return-void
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
