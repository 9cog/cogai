.class public interface abstract Lede;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final b:Lj$/util/OptionalLong;

.field public static final c:Lj$/util/OptionalLong;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Lj$/util/OptionalLong;->empty()Lj$/util/OptionalLong;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lede;->b:Lj$/util/OptionalLong;

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1}, Lj$/util/OptionalLong;->of(J)Lj$/util/OptionalLong;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lede;->c:Lj$/util/OptionalLong;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method
