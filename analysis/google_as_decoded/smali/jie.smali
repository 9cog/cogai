.class public final synthetic Ljie;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljif;

.field public final synthetic b:Lnzn;


# direct methods
.method public synthetic constructor <init>(Lnzn;Ljif;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljie;->b:Lnzn;

    .line 5
    .line 6
    iput-object p2, p0, Ljie;->a:Ljif;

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
.method public final call()Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, Lnfq;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Lnfq;-><init>([B[B)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Ljie;->b:Lnzn;

    .line 8
    .line 9
    iget-object p0, p0, Ljie;->a:Ljif;

    .line 10
    .line 11
    :try_start_0
    iget-object v3, v2, Lnzn;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Ljgz;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljgz;->e()Lnzn;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iget-object v4, v2, Lnzn;->b:Ljava/lang/Object;

    .line 20
    .line 21
    new-instance v5, Ljyv;

    .line 22
    .line 23
    invoke-direct {v5, p0}, Ljyv;-><init>(Lmpk;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    new-array p0, p0, [Lnfq;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    aput-object v0, p0, v6

    .line 31
    .line 32
    iput-object p0, v5, Ljyv;->a:[Lnfq;

    .line 33
    .line 34
    check-cast v4, Landroid/net/Uri;

    .line 35
    .line 36
    invoke-virtual {v3, v4, v5}, Lnzn;->j(Landroid/net/Uri;Ljxh;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Void;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p0

    .line 44
    iget-object v0, v2, Lnzn;->c:Ljava/lang/Object;

    .line 45
    .line 46
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 47
    .line 48
    check-cast v0, Ljgz;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljgz;->b()Lmar;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v2, v2, Lnzn;->a:Ljava/lang/Object;

    .line 55
    .line 56
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v4, "Failed to update snapshot for %s flags may be stale."

    .line 61
    .line 62
    invoke-static {v3, v0, p0, v4, v2}, Lhnd;->O(Ljava/util/logging/Level;Ljava/util/concurrent/Executor;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-object v1
    .line 66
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
