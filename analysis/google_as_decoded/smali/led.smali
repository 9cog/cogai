.class public final Lled;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lj$/util/stream/Collector;

.field public static final b:Lj$/util/stream/Collector;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Llea;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Llea;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v2, Lleb;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Lleb;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Lldy;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v3, v4}, Lldy;-><init>(I)V

    .line 16
    .line 17
    .line 18
    new-instance v5, Lldz;

    .line 19
    .line 20
    invoke-direct {v5, v4}, Lldz;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-array v6, v4, [Lj$/util/stream/Collector$Characteristics;

    .line 24
    .line 25
    invoke-static {v0, v2, v3, v5, v6}, Lj$/util/stream/Collector$-CC;->of(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BinaryOperator;Ljava/util/function/Function;[Lj$/util/stream/Collector$Characteristics;)Lj$/util/stream/Collector;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lled;->a:Lj$/util/stream/Collector;

    .line 30
    .line 31
    new-instance v0, Llea;

    .line 32
    .line 33
    invoke-direct {v0, v4}, Llea;-><init>(I)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lleb;

    .line 37
    .line 38
    invoke-direct {v2, v4}, Lleb;-><init>(I)V

    .line 39
    .line 40
    .line 41
    new-instance v3, Lldy;

    .line 42
    .line 43
    const/4 v5, 0x2

    .line 44
    invoke-direct {v3, v5}, Lldy;-><init>(I)V

    .line 45
    .line 46
    .line 47
    new-instance v6, Lldz;

    .line 48
    .line 49
    invoke-direct {v6, v5}, Lldz;-><init>(I)V

    .line 50
    .line 51
    .line 52
    new-array v7, v4, [Lj$/util/stream/Collector$Characteristics;

    .line 53
    .line 54
    invoke-static {v0, v2, v3, v6, v7}, Lj$/util/stream/Collector$-CC;->of(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BinaryOperator;Ljava/util/function/Function;[Lj$/util/stream/Collector$Characteristics;)Lj$/util/stream/Collector;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lled;->b:Lj$/util/stream/Collector;

    .line 59
    .line 60
    new-instance v0, Llea;

    .line 61
    .line 62
    invoke-direct {v0, v5}, Llea;-><init>(I)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Lleb;

    .line 66
    .line 67
    invoke-direct {v2, v5}, Lleb;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v3, Lldy;

    .line 71
    .line 72
    invoke-direct {v3, v1}, Lldy;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v5, Lldz;

    .line 76
    .line 77
    invoke-direct {v5, v1}, Lldz;-><init>(I)V

    .line 78
    .line 79
    .line 80
    new-array v1, v4, [Lj$/util/stream/Collector$Characteristics;

    .line 81
    .line 82
    invoke-static {v0, v2, v3, v5, v1}, Lj$/util/stream/Collector$-CC;->of(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BinaryOperator;Ljava/util/function/Function;[Lj$/util/stream/Collector$Characteristics;)Lj$/util/stream/Collector;

    .line 83
    .line 84
    .line 85
    return-void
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

.method public static a(Ljava/util/function/Function;Ljava/util/function/Function;)Lj$/util/stream/Collector;
    .locals 4

    .line 1
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Llea;

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    invoke-direct {v0, v1}, Llea;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v2, Llec;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, p0, p1, v3}, Llec;-><init>(Ljava/util/function/Function;Ljava/util/function/Function;I)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Lldy;

    .line 20
    .line 21
    invoke-direct {p0, v1}, Lldy;-><init>(I)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lldz;

    .line 25
    .line 26
    invoke-direct {p1, v1}, Lldz;-><init>(I)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    new-array v1, v1, [Lj$/util/stream/Collector$Characteristics;

    .line 31
    .line 32
    invoke-static {v0, v2, p0, p1, v1}, Lj$/util/stream/Collector$-CC;->of(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BinaryOperator;Ljava/util/function/Function;[Lj$/util/stream/Collector$Characteristics;)Lj$/util/stream/Collector;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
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

.method public static b(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;)Lj$/util/stream/Collector;
    .locals 2

    .line 1
    new-instance v0, Llea;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Llea;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p1, p2, v0}, Lj$/util/stream/Collectors;->toMap(Ljava/util/function/Function;Ljava/util/function/Function;Ljava/util/function/BinaryOperator;Ljava/util/function/Supplier;)Lj$/util/stream/Collector;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, Lldz;

    .line 12
    .line 13
    invoke-direct {p1, v1}, Lldz;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, Lj$/util/stream/Collectors;->collectingAndThen(Lj$/util/stream/Collector;Ljava/util/function/Function;)Lj$/util/stream/Collector;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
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
.end method

.method public static c(Ljava/util/function/Function;Ljava/util/function/Function;)Lj$/util/stream/Collector;
    .locals 4

    .line 1
    const-string v0, "valueFunction"

    .line 2
    .line 3
    invoke-static {p1, v0}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Llea;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-direct {v0, v1}, Llea;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Llec;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, p0, p1, v3}, Llec;-><init>(Ljava/util/function/Function;Ljava/util/function/Function;I)V

    .line 16
    .line 17
    .line 18
    new-instance p0, Lldy;

    .line 19
    .line 20
    invoke-direct {p0, v1}, Lldy;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lldz;

    .line 24
    .line 25
    invoke-direct {p1, v1}, Lldz;-><init>(I)V

    .line 26
    .line 27
    .line 28
    new-array v1, v3, [Lj$/util/stream/Collector$Characteristics;

    .line 29
    .line 30
    invoke-static {v0, v2, p0, p1, v1}, Lj$/util/stream/Collector$-CC;->of(Ljava/util/function/Supplier;Ljava/util/function/BiConsumer;Ljava/util/function/BinaryOperator;Ljava/util/function/Function;[Lj$/util/stream/Collector$Characteristics;)Lj$/util/stream/Collector;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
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
