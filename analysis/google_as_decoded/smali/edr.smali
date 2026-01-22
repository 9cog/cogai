.class public final Ledr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledh;


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# instance fields
.field private final c:Lhei;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflf;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ledr;->b:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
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
.end method

.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ledr;->c:Lhei;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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
.end method


# virtual methods
.method public final a()Lhei;
    .locals 0

    .line 1
    iget-object p0, p0, Ledr;->c:Lhei;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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
.end method

.method public final b(Ljava/lang/String;Z)Z
    .locals 2

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lheb;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Ledr;->c:Lhei;

    .line 11
    .line 12
    invoke-static {p0, v0}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v0, Ledr;->b:Llph;

    .line 17
    .line 18
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "Device Config Flag Read; Flag %s: %s (default = %s)"

    .line 23
    .line 24
    invoke-interface {v0, v1, p1, p0, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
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

.method public final c(Ljava/lang/String;D)D
    .locals 3

    .line 1
    double-to-float v0, p2

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lhed;

    .line 7
    .line 8
    invoke-direct {v1, p1, v0}, Lhed;-><init>(Ljava/lang/String;Ljava/lang/Float;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Ledr;->c:Lhei;

    .line 12
    .line 13
    invoke-static {p0, v1}, Lhfc;->d(Lhei;Lhed;)Ljava/lang/Float;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    float-to-double v0, p0

    .line 22
    sget-object p0, Ledr;->b:Llph;

    .line 23
    .line 24
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const-string p3, "Device Config Flag Read; Flag %s: %s (default = %s)"

    .line 37
    .line 38
    invoke-interface {p0, p3, p1, v2, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-wide v0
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

.method public final d(Ljava/lang/String;J)J
    .locals 1

    .line 1
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, Lhef;

    .line 6
    .line 7
    invoke-direct {p3, p1, p2}, Lhef;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Ledr;->c:Lhei;

    .line 11
    .line 12
    invoke-static {p0, p3}, Lhfc;->f(Lhei;Lhef;)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p3, Ledr;->b:Llph;

    .line 17
    .line 18
    invoke-virtual {p3}, Llpf;->l()Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    const-string v0, "Device Config Flag Read; Flag %s: %s (default = %s)"

    .line 23
    .line 24
    invoke-interface {p3, v0, p1, p0, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide p0

    .line 31
    return-wide p0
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

.method public final e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lheg;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ledr;->c:Lhei;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lhfc;->g(Lhei;Lheg;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Ledr;->b:Llph;

    .line 13
    .line 14
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "Device Config Flag Read; Flag %s: %s\t\t\t(default = %s)"

    .line 19
    .line 20
    invoke-interface {v0, v1, p1, p0, p2}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const-string p1, "also(...)"

    .line 24
    .line 25
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object p0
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
