.class public Lf0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Le0/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, Le0/a;

    invoke-static {v0}, Le0/b;->a(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object v0

    check-cast v0, Le0/a;

    iput-object v0, p0, Lf0/a;->a:Le0/a;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lf0/a;->a:Le0/a;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Le0/a;->a()I

    move-result v0

    :goto_0
    return v0
.end method
