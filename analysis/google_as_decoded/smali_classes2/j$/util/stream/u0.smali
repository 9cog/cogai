.class public final synthetic Lj$/util/stream/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/stream/LongStream;


# instance fields
.field public final synthetic a:Lj$/util/stream/v0;


# direct methods
.method private synthetic constructor <init>(Lj$/util/stream/v0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    return-void
.end method

.method public static synthetic j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    instance-of v0, p0, Lj$/util/stream/t0;

    if-eqz v0, :cond_1

    check-cast p0, Lj$/util/stream/t0;

    iget-object p0, p0, Lj$/util/stream/t0;->a:Ljava/util/stream/LongStream;

    return-object p0

    :cond_1
    new-instance v0, Lj$/util/stream/u0;

    invoke-direct {v0, p0}, Lj$/util/stream/u0;-><init>(Lj$/util/stream/v0;)V

    return-object v0
.end method


# virtual methods
.method public final synthetic allMatch(Ljava/util/function/LongPredicate;)Z
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->r()Z

    move-result p1

    return p1
.end method

.method public final synthetic anyMatch(Ljava/util/function/LongPredicate;)Z
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->o()Z

    move-result p1

    return p1
.end method

.method public final synthetic asDoubleStream()Ljava/util/stream/DoubleStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->asDoubleStream()Lj$/util/stream/DoubleStream;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/K;->j(Lj$/util/stream/DoubleStream;)Ljava/util/stream/DoubleStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic average()Ljava/util/OptionalDouble;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->average()Lj$/util/OptionalDouble;

    move-result-object v0

    invoke-static {v0}, Lj$/util/L;->m(Lj$/util/OptionalDouble;)Ljava/util/OptionalDouble;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic boxed()Ljava/util/stream/Stream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->boxed()Lj$/util/stream/Stream;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/o3;->j(Lj$/util/stream/Stream;)Ljava/util/stream/Stream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic close()V
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->close()V

    return-void
.end method

.method public final synthetic collect(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1, p2, p3}, Lj$/util/stream/v0;->collect(Ljava/util/function/Supplier;Ljava/util/function/ObjLongConsumer;Ljava/util/function/BiConsumer;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic count()J
    .locals 2

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->count()J

    move-result-wide v0

    return-wide v0
.end method

.method public final synthetic distinct()Ljava/util/stream/LongStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->distinct()Lj$/util/stream/v0;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic dropWhile(Ljava/util/function/LongPredicate;)Ljava/util/stream/LongStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->c()Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    instance-of v1, p1, Lj$/util/stream/u0;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/util/stream/u0;

    iget-object p1, p1, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic filter(Ljava/util/function/LongPredicate;)Ljava/util/stream/LongStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->b()Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic findAny()Ljava/util/OptionalLong;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->findAny()Lj$/util/OptionalLong;

    move-result-object v0

    invoke-static {v0}, Lj$/util/L;->o(Lj$/util/OptionalLong;)Ljava/util/OptionalLong;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic findFirst()Ljava/util/OptionalLong;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->findFirst()Lj$/util/OptionalLong;

    move-result-object v0

    invoke-static {v0}, Lj$/util/L;->o(Lj$/util/OptionalLong;)Ljava/util/OptionalLong;

    move-result-object v0

    return-object v0
.end method

.method public final flatMap(Ljava/util/function/LongFunction;)Ljava/util/stream/LongStream;
    .locals 3

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    .line 2
    .line 3
    new-instance v1, Lj$/util/stream/a;

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lj$/util/stream/a;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v1, Lj$/util/stream/a;->b:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lj$/util/stream/v0;->e(Lj$/util/stream/a;)Lj$/util/stream/v0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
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
.end method

.method public final synthetic forEach(Ljava/util/function/LongConsumer;)V
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/v0;->forEach(Ljava/util/function/LongConsumer;)V

    return-void
.end method

.method public final synthetic forEachOrdered(Ljava/util/function/LongConsumer;)V
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/v0;->forEachOrdered(Ljava/util/function/LongConsumer;)V

    return-void
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic isParallel()Z
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->isParallel()Z

    move-result v0

    return v0
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic iterator()Ljava/util/PrimitiveIterator$OfLong;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->iterator()Lj$/util/J;

    move-result-object v0

    invoke-static {v0}, Lj$/util/I;->a(Lj$/util/J;)Ljava/util/PrimitiveIterator$OfLong;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic limit(J)Ljava/util/stream/LongStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1, p2}, Lj$/util/stream/v0;->limit(J)Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic map(Ljava/util/function/LongUnaryOperator;)Ljava/util/stream/LongStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->d()Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic mapToDouble(Ljava/util/function/LongToDoubleFunction;)Ljava/util/stream/DoubleStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->k()Lj$/util/stream/DoubleStream;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/K;->j(Lj$/util/stream/DoubleStream;)Ljava/util/stream/DoubleStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic mapToInt(Ljava/util/function/LongToIntFunction;)Ljava/util/stream/IntStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->v()Lj$/util/stream/IntStream;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/l0;->j(Lj$/util/stream/IntStream;)Ljava/util/stream/IntStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic mapToObj(Ljava/util/function/LongFunction;)Ljava/util/stream/Stream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/v0;->mapToObj(Ljava/util/function/LongFunction;)Lj$/util/stream/Stream;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/o3;->j(Lj$/util/stream/Stream;)Ljava/util/stream/Stream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic max()Ljava/util/OptionalLong;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->max()Lj$/util/OptionalLong;

    move-result-object v0

    invoke-static {v0}, Lj$/util/L;->o(Lj$/util/OptionalLong;)Ljava/util/OptionalLong;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic min()Ljava/util/OptionalLong;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->min()Lj$/util/OptionalLong;

    move-result-object v0

    invoke-static {v0}, Lj$/util/L;->o(Lj$/util/OptionalLong;)Ljava/util/OptionalLong;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic noneMatch(Ljava/util/function/LongPredicate;)Z
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->g()Z

    move-result p1

    return p1
.end method

.method public final synthetic onClose(Ljava/lang/Runnable;)Ljava/util/stream/BaseStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/BaseStream;->onClose(Ljava/lang/Runnable;)Lj$/util/stream/BaseStream;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/h;->j(Lj$/util/stream/BaseStream;)Ljava/util/stream/BaseStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic parallel()Ljava/util/stream/BaseStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->parallel()Lj$/util/stream/BaseStream;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/h;->j(Lj$/util/stream/BaseStream;)Ljava/util/stream/BaseStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic parallel()Ljava/util/stream/LongStream;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->parallel()Lj$/util/stream/v0;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic peek(Ljava/util/function/LongConsumer;)Ljava/util/stream/LongStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/v0;->peek(Ljava/util/function/LongConsumer;)Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic reduce(JLjava/util/function/LongBinaryOperator;)J
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1, p2, p3}, Lj$/util/stream/v0;->reduce(JLjava/util/function/LongBinaryOperator;)J

    move-result-wide p1

    return-wide p1
.end method

.method public final synthetic reduce(Ljava/util/function/LongBinaryOperator;)Ljava/util/OptionalLong;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1}, Lj$/util/stream/v0;->reduce(Ljava/util/function/LongBinaryOperator;)Lj$/util/OptionalLong;

    move-result-object p1

    invoke-static {p1}, Lj$/util/L;->o(Lj$/util/OptionalLong;)Ljava/util/OptionalLong;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic sequential()Ljava/util/stream/BaseStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->sequential()Lj$/util/stream/BaseStream;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/h;->j(Lj$/util/stream/BaseStream;)Ljava/util/stream/BaseStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic sequential()Ljava/util/stream/LongStream;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->sequential()Lj$/util/stream/v0;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic skip(J)Ljava/util/stream/LongStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0, p1, p2}, Lj$/util/stream/v0;->skip(J)Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic sorted()Ljava/util/stream/LongStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->sorted()Lj$/util/stream/v0;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic spliterator()Ljava/util/Spliterator$OfLong;
    .locals 1

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->spliterator()Lj$/util/W;

    move-result-object v0

    invoke-static {v0}, Lj$/util/V;->a(Lj$/util/W;)Ljava/util/Spliterator$OfLong;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic spliterator()Ljava/util/Spliterator;
    .locals 1

    .line 2
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->spliterator()Lj$/util/Spliterator;

    move-result-object v0

    invoke-static {v0}, Lj$/util/b0;->a(Lj$/util/Spliterator;)Ljava/util/Spliterator;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic sum()J
    .locals 2

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->sum()J

    move-result-wide v0

    return-wide v0
.end method

.method public final summaryStatistics()Ljava/util/LongSummaryStatistics;
    .locals 2

    .line 1
    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    .line 2
    .line 3
    invoke-interface {v0}, Lj$/util/stream/v0;->summaryStatistics()Lj$/util/w;

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/Error;

    .line 7
    .line 8
    const-string v1, "Java 8+ API desugaring (library desugaring) cannot convert to java.util.LongSummaryStatistics"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
.end method

.method public final synthetic takeWhile(Ljava/util/function/LongPredicate;)Ljava/util/stream/LongStream;
    .locals 0

    iget-object p1, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {p1}, Lj$/util/stream/v0;->a()Lj$/util/stream/v0;

    move-result-object p1

    invoke-static {p1}, Lj$/util/stream/u0;->j(Lj$/util/stream/v0;)Ljava/util/stream/LongStream;

    move-result-object p1

    return-object p1
.end method

.method public final synthetic toArray()[J
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/v0;->toArray()[J

    move-result-object v0

    return-object v0
.end method

.method public final synthetic unordered()Ljava/util/stream/BaseStream;
    .locals 1

    iget-object v0, p0, Lj$/util/stream/u0;->a:Lj$/util/stream/v0;

    invoke-interface {v0}, Lj$/util/stream/BaseStream;->unordered()Lj$/util/stream/BaseStream;

    move-result-object v0

    invoke-static {v0}, Lj$/util/stream/h;->j(Lj$/util/stream/BaseStream;)Ljava/util/stream/BaseStream;

    move-result-object v0

    return-object v0
.end method
