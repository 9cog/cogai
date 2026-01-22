.class public final synthetic Lnno;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lnno;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnno;->b:Ljava/lang/Object;

    iput-object p2, p0, Lnno;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lnxt;I)V
    .locals 0

    .line 2
    iput p3, p0, Lnno;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnno;->a:Ljava/lang/Object;

    iput-object p2, p0, Lnno;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lnnv;Lnkf;I)V
    .locals 0

    .line 3
    iput p3, p0, Lnno;->c:I

    iput-object p2, p0, Lnno;->a:Ljava/lang/Object;

    iput-object p1, p0, Lnno;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lnno;->c:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnno;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lnns;

    .line 9
    .line 10
    iget-object v0, v0, Lnns;->b:Lnpd;

    .line 11
    .line 12
    iget-object p0, p0, Lnno;->b:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Lnpd;->d(Lnxt;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lnno;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lnns;

    .line 21
    .line 22
    iget-object v0, v0, Lnns;->b:Lnpd;

    .line 23
    .line 24
    iget-object p0, p0, Lnno;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Lniy;

    .line 27
    .line 28
    invoke-interface {v0, p0}, Lnpd;->c(Lniy;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    iget-object v0, p0, Lnno;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lnns;

    .line 35
    .line 36
    iget-object v0, v0, Lnns;->b:Lnpd;

    .line 37
    .line 38
    sget-object v1, Lnpc;->a:Lnpc;

    .line 39
    .line 40
    new-instance v2, Lniy;

    .line 41
    .line 42
    invoke-direct {v2}, Lniy;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lnno;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lnkf;

    .line 48
    .line 49
    invoke-interface {v0, p0, v1, v2}, Lnpd;->a(Lnkf;Lnpc;Lniy;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_2
    iget-object v0, p0, Lnno;->a:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lnns;

    .line 56
    .line 57
    iget-object v0, v0, Lnns;->b:Lnpd;

    .line 58
    .line 59
    iget-object p0, p0, Lnno;->b:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-interface {v0, p0}, Lnpd;->d(Lnxt;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_3
    iget-object v0, p0, Lnno;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lnnq;

    .line 68
    .line 69
    iget-object v0, v0, Lnnq;->c:Lnxg;

    .line 70
    .line 71
    iget-object p0, p0, Lnno;->b:Ljava/lang/Object;

    .line 72
    .line 73
    invoke-interface {v0, p0}, Lnxg;->d(Lnxt;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_4
    iget-object v0, p0, Lnno;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lnnq;

    .line 80
    .line 81
    iget-object v0, v0, Lnnq;->c:Lnxg;

    .line 82
    .line 83
    iget-object p0, p0, Lnno;->a:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p0, Lnkf;

    .line 86
    .line 87
    invoke-interface {v0, p0}, Lnxg;->a(Lnkf;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_5
    iget-object v0, p0, Lnno;->b:Ljava/lang/Object;

    .line 92
    .line 93
    monitor-enter v0

    .line 94
    :try_start_0
    iget-object v1, p0, Lnno;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object v2, p0, Lnno;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v2, Lnkf;

    .line 99
    .line 100
    check-cast v1, Lnnv;

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Lnnv;->g(Lnkf;)V

    .line 103
    .line 104
    .line 105
    iget-object p0, p0, Lnno;->b:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, Lnnv;

    .line 108
    .line 109
    invoke-virtual {p0}, Lnnv;->h()V

    .line 110
    .line 111
    .line 112
    monitor-exit v0

    .line 113
    return-void

    .line 114
    :catchall_0
    move-exception p0

    .line 115
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    throw p0

    .line 117
    :pswitch_6
    iget-object v0, p0, Lnno;->a:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v0, Lnnq;

    .line 120
    .line 121
    iget-object v0, v0, Lnnq;->c:Lnxg;

    .line 122
    .line 123
    iget-object p0, p0, Lnno;->b:Ljava/lang/Object;

    .line 124
    .line 125
    invoke-interface {v0, p0}, Lnxg;->d(Lnxt;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
