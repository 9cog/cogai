.class final Ln5/m$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk5/p;
.implements Lk5/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Ln5/m;


# direct methods
.method private constructor <init>(Ln5/m;)V
    .locals 0

    iput-object p1, p0, Ln5/m$b;->a:Ln5/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Ln5/m;Ln5/m$a;)V
    .locals 0

    invoke-direct {p0, p1}, Ln5/m$b;-><init>(Ln5/m;)V

    return-void
.end method
