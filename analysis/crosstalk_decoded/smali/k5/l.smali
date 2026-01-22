.class public final Lk5/l;
.super Lk5/j;
.source "SourceFile"


# static fields
.field public static final e:Lk5/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lk5/l;

    invoke-direct {v0}, Lk5/l;-><init>()V

    sput-object v0, Lk5/l;->e:Lk5/l;

    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-direct {p0}, Lk5/j;-><init>()V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Lk5/l;

    return p1
.end method

.method public hashCode()I
    .locals 1

    const-class v0, Lk5/l;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
