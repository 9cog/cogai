.class public final Lq3/n0;
.super Lq3/p0;
.source "SourceFile"


# direct methods
.method private constructor <init>()V
    .locals 2

    new-instance v0, Lq3/a1;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lq3/a1;-><init>(I)V

    invoke-direct {p0, v0}, Lq3/p0;-><init>(Ljava/util/Map;)V

    return-void
.end method

.method public static p()Lq3/n0;
    .locals 1

    new-instance v0, Lq3/n0;

    invoke-direct {v0}, Lq3/n0;-><init>()V

    return-object v0
.end method


# virtual methods
.method final bridge synthetic g()Ljava/util/Collection;
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    return-object v0
.end method
