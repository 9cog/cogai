.class public final synthetic Lu5/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# static fields
.field public static final synthetic a:Lu5/d;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lu5/d;

    invoke-direct {v0}, Lu5/d;-><init>()V

    sput-object v0, Lu5/d;->a:Lu5/d;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc5/d;)Ljava/lang/Object;
    .locals 2

    const-class v0, Lx5/j;

    new-instance v1, Lx5/d;

    invoke-interface {p1, v0}, Lc5/d;->b(Ljava/lang/Class;)Lj5/b;

    move-result-object p1

    invoke-direct {v1, p1}, Lx5/d;-><init>(Lj5/b;)V

    return-object v1
.end method
