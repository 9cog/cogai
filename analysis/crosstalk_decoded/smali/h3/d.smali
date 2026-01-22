.class public Lh3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/b;


# static fields
.field private static final a:Lh3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lh3/d;

    invoke-direct {v0}, Lh3/d;-><init>()V

    sput-object v0, Lh3/d;->a:Lh3/d;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()Lh3/b;
    .locals 1

    sget-object v0, Lh3/d;->a:Lh3/d;

    return-object v0
.end method
