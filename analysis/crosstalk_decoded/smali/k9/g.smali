.class public Lk9/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field protected static a:Lk9/g;


# direct methods
.method protected constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lk9/g;
    .locals 1

    sget-object v0, Lk9/g;->a:Lk9/g;

    if-nez v0, :cond_0

    new-instance v0, Lk9/g;

    invoke-direct {v0}, Lk9/g;-><init>()V

    sput-object v0, Lk9/g;->a:Lk9/g;

    :cond_0
    sget-object v0, Lk9/g;->a:Lk9/g;

    return-object v0
.end method
