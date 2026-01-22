.class public interface abstract Lz2/a$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz2/a$d$c;,
        Lz2/a$d$b;,
        Lz2/a$d$a;
    }
.end annotation


# static fields
.field public static final a:Lz2/a$d$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lz2/a$d$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz2/a$d$c;-><init>(Lz2/o;)V

    sput-object v0, Lz2/a$d;->a:Lz2/a$d$c;

    return-void
.end method
