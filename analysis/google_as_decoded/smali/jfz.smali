.class public final Ljfz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field private final a:Ljfv;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ljfz;-><init>([B)V

    return-void
.end method

.method public synthetic constructor <init>([B)V
    .locals 1

    .line 2
    new-instance p1, Ljfv;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljfv;-><init>([B)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljfv;

    iget-object p1, p1, Ljfv;->a:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Lobr;->H(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    invoke-direct {v0, p1}, Ljfv;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, Ljfz;->a:Ljfv;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ljfz;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget-object p0, p0, Ljfz;->a:Ljfv;

    .line 12
    .line 13
    check-cast p1, Ljfz;

    .line 14
    .line 15
    iget-object p1, p1, Ljfz;->a:Ljfv;

    .line 16
    .line 17
    invoke-static {p0, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
    .line 25
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Ljfz;->a:Ljfv;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljfv;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
