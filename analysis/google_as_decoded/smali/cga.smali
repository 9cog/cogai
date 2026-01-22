.class public final synthetic Lcga;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcgb;Ljava/util/List;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcga;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcga;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcga;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map$Entry;Llgq;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcga;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcga;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcga;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lcga;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcgc;->a:Llph;

    .line 6
    .line 7
    iget-object v0, p0, Lcga;->b:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcey;

    .line 14
    .line 15
    iget-object p0, p0, Lcga;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Llgq;

    .line 18
    .line 19
    invoke-interface {v0, p0}, Lcey;->a(Llgq;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lcga;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcgb;

    .line 26
    .line 27
    iget-object v0, v0, Lcgb;->a:Lcgc;

    .line 28
    .line 29
    iget-object v1, v0, Lcgc;->f:Lj$/util/concurrent/ConcurrentHashMap;

    .line 30
    .line 31
    iget-object p0, p0, Lcga;->b:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v0, v1, p0}, Lcgc;->e(Lj$/util/concurrent/ConcurrentHashMap;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v0, Lcgc;->g:Lj$/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    invoke-virtual {p0}, Lj$/util/concurrent/ConcurrentHashMap;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_1

    .line 43
    .line 44
    iget-boolean p0, v0, Lcgc;->e:Z

    .line 45
    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    iput-boolean p0, v0, Lcgc;->e:Z

    .line 50
    .line 51
    iget-object p0, v0, Lcgc;->c:Lmar;

    .line 52
    .line 53
    new-instance v1, Lcfz;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v1, v0, v2}, Lcfz;-><init>(Lcgc;I)V

    .line 57
    .line 58
    .line 59
    const-wide/16 v2, 0x64

    .line 60
    .line 61
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 62
    .line 63
    invoke-interface {p0, v1, v2, v3, v0}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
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
