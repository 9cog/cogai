.class public final synthetic Lbxd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbxf;

.field public final synthetic b:Lboa;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field private final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lbxf;Lbdy;Labs;Lboa;I)V
    .locals 0

    .line 1
    iput p5, p0, Lbxd;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbxd;->a:Lbxf;

    iput-object p2, p0, Lbxd;->c:Ljava/lang/Object;

    iput-object p3, p0, Lbxd;->d:Ljava/lang/Object;

    iput-object p4, p0, Lbxd;->b:Lboa;

    return-void
.end method

.method public synthetic constructor <init>(Lbxf;Lboq;Ljava/lang/Object;Lboa;I)V
    .locals 0

    .line 2
    iput p5, p0, Lbxd;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbxd;->a:Lbxf;

    iput-object p2, p0, Lbxd;->d:Ljava/lang/Object;

    iput-object p3, p0, Lbxd;->c:Ljava/lang/Object;

    iput-object p4, p0, Lbxd;->b:Lboa;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lbxd;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lbxd;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Labs;

    .line 11
    .line 12
    iget-object v0, v0, Labs;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lbqi;

    .line 15
    .line 16
    invoke-virtual {v0}, Lbqi;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lbxd;->a:Lbxf;

    .line 21
    .line 22
    iget-object v2, p0, Lbxd;->b:Lboa;

    .line 23
    .line 24
    iget-object p0, p0, Lbxd;->d:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v1, v1, Lbxf;->c:Lcap;

    .line 27
    .line 28
    check-cast p0, Lboq;

    .line 29
    .line 30
    invoke-interface {v1, p0, v0, v2}, Lcap;->f(Lboq;Ljava/lang/String;Lboa;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object v0, p0, Lbxd;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lbqi;

    .line 37
    .line 38
    invoke-virtual {v0}, Lbqi;->b()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget-object v1, p0, Lbxd;->a:Lbxf;

    .line 43
    .line 44
    iget-object v2, p0, Lbxd;->b:Lboa;

    .line 45
    .line 46
    iget-object p0, p0, Lbxd;->d:Ljava/lang/Object;

    .line 47
    .line 48
    iget-object v1, v1, Lbxf;->c:Lcap;

    .line 49
    .line 50
    check-cast p0, Lboq;

    .line 51
    .line 52
    invoke-interface {v1, p0, v0, v2}, Lcap;->g(Lboq;Ljava/lang/String;Lboa;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    iget-object v0, p0, Lbxd;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lbdy;

    .line 59
    .line 60
    invoke-virtual {v0}, Lbdy;->c()V

    .line 61
    .line 62
    .line 63
    iget-object v4, p0, Lbxd;->d:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v0, v4

    .line 66
    check-cast v0, Labs;

    .line 67
    .line 68
    invoke-virtual {v0}, Labs;->s()Landroid/content/ComponentName;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lboq;->c(Landroid/content/ComponentName;)Lboq;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    iget-object v5, p0, Lbxd;->b:Lboa;

    .line 77
    .line 78
    new-instance v0, Lbxd;

    .line 79
    .line 80
    iget-object p0, p0, Lbxd;->a:Lbxf;

    .line 81
    .line 82
    const/4 v6, 0x2

    .line 83
    move-object v1, v0

    .line 84
    move-object v2, p0

    .line 85
    invoke-direct/range {v1 .. v6}, Lbxd;-><init>(Lbxf;Lboq;Ljava/lang/Object;Lboa;I)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, Lbxf;->d:Lmar;

    .line 89
    .line 90
    invoke-interface {p0, v0}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 91
    .line 92
    .line 93
    return-void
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
